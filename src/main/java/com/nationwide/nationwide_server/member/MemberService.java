package com.nationwide.nationwide_server.member;

import com.nationwide.nationwide_server.core.properties.UploadProperties;
import com.nationwide.nationwide_server.core.util.UploadFile;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.fileupload.FileUpload;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UploadFile uploadFile;
    private final UploadProperties uploadProperties;

    @Transactional
    public void save(MemberRequestDTO.SaveDTO saveDTO){

        try {

            String imagePath = uploadFile.uploadImage(saveDTO.getProfileImage(),uploadProperties.getMemberDir());
            uploadFile.deleteProfileImage(imagePath,uploadProperties.getMemberDir());

            Member member = saveDTO.toEntity(imagePath);

            Optional<Member> existingMember = memberRepository.findByUserName(saveDTO.getUsername());

            if(existingMember.isPresent()){
                throw new RuntimeException("이미 존재하는 유저입니다");
            }

            if(!saveDTO.getPassword().equals(saveDTO.getRePassword())){
                throw new RuntimeException("비밀번호가 일치하지 않습니다.");
            }

            member.setPassword(bCryptPasswordEncoder.encode(member.getPassword()));
            memberRepository.save(member);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public MemberResponseDTO.DetailDTO findByUserInfo(Long userId){
        Member member = findByUserId(userId);
        return new MemberResponseDTO.DetailDTO(member);
    }

    public Member findByUserId(Long userId){
        return memberRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("해당 유저를 찾을 수없습니다"));
    }

    public Member Login(MemberRequestDTO.LoginDTO loginDTO){
        Member member = memberRepository.findByUserName(loginDTO.getUsername())
                .orElseThrow(() -> new RuntimeException("존재하지 않는 아이디 입니다"));

        if(!bCryptPasswordEncoder.matches(loginDTO.getPassword(), member.getPassword())){
            throw new RuntimeException("비밀번호가 일치하지 않습니다");
        }

        return member;
    }

}
