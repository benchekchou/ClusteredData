package hamza.patient.net.clustereddata.services;

import hamza.patient.net.clustereddata.models.CodeIso;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CodeIsoService {

    private static final Logger log = LoggerFactory.getLogger(CodeIsoService.class);

    private final FileIsoService fileIsoService;
    private List<CodeIso> codeIsoList;
    private Set<String> isoCodeSet;

    public CodeIsoService(FileIsoService fileIsoService) {
        this.fileIsoService = fileIsoService;
    }

    @PostConstruct
    void init() {
        codeIsoList = this.fileIsoService.loadCodeIsos();
        isoCodeSet = new HashSet<>();

        codeIsoList.forEach(codeIso -> isoCodeSet.add(codeIso.getCodeISO()));

        log.info("Loaded {} ISO currency codes", codeIsoList.size());
    }

    public List<CodeIso> getCodeIsos() {
        return codeIsoList;
    }

    public boolean isExist(String codeIso) {
        return isoCodeSet.contains(codeIso);
    }
}
