package com.green.gallery_jwt_jpa.application.account;

import com.green.gallery_jwt_jpa.application.account.model.AccountJoinReq;
import com.green.gallery_jwt_jpa.application.account.model.AccountLoginReq;
import com.green.gallery_jwt_jpa.application.account.model.AccountLoginRes;
import com.green.gallery_jwt_jpa.config.model.JwtUser;
import com.green.gallery_jwt_jpa.entity.Members;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountMapper accountMapper;
    private final AccountRepository accountRepository;

    public int join(AccountJoinReq req) {
        String hashedPw = BCrypt.hashpw(req.getLoginPw(), BCrypt.gensalt());
        //암호화가 된 비밀번호를 갖는 AccountJoinReq 객체를 만들어주세요. (아이디, 이름 갖고 있고)
        AccountJoinReq changedReq = new AccountJoinReq(req.getName(), req.getLoginId(), hashedPw);

        Members members = new Members();
        members.setLoginId(req.getLoginId());
        members.setLoginPw(hashedPw);
        members.setName(req.getName());

        members.addRole("ROLE_USER_1");

        accountRepository.save(members);
        return 1;
    }

    public AccountLoginRes login(AccountLoginReq req) {
        Members members = accountRepository.findByLoginId(req.getLoginId());

        //아이디가 없거나 비밀번호가 다르다면
        if(members == null || !BCrypt.checkpw(req.getLoginPw(), members.getLoginPw())) {
            return null; //return null; 처리
        }
        //로그인 성공! 로그인 한 사용자의 role 가져오기
        List<String> roles = members.getRoles().stream()
                .map(item -> item.getMembersRolesIds()
                .getRoleName()).collect(Collectors.toList());

        JwtUser jwtuser = new JwtUser(members.getId(), roles);

        AccountLoginRes accountLoginRes = new AccountLoginRes();
        accountLoginRes.setJwtUser(jwtuser);
        accountLoginRes.setId(members.getId());
        log.info("roles = {}", roles);
        return accountLoginRes;
    }

}
