package org.example.market.entity.template;

import org.example.market.utils.CommonUtils;
import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditAwareImpl implements AuditorAware<Long> {
    @Override
    public Optional<Long> getCurrentAuditor() {
        return Optional.ofNullable(CommonUtils.getCurrentUserId());
    }
}
