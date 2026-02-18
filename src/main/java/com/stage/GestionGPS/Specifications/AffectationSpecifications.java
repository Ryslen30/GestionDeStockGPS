package com.stage.GestionGPS.Specifications;

import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.Status;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AffectationSpecifications {

    public static Specification<Affectation> filter(
            String materielNumSerie,
            String directionCode,
            String responsableCode,
            Date dateFrom,
            Date dateTo,
            Status status
    ) {
        return (root, query, cb) -> {
            List<Predicate> p = new ArrayList<>();

            if (materielNumSerie != null && !materielNumSerie.trim().isEmpty()) {
                p.add(cb.equal(root.get("materiel").get("numSerie"), materielNumSerie.trim()));
            }

            if (directionCode != null && !directionCode.trim().isEmpty()) {
                p.add(cb.equal(root.get("direction").get("code"), directionCode.trim()));
            }

            if (responsableCode != null && !responsableCode.trim().isEmpty()) {
                p.add(cb.equal(root.get("responsable").get("codeBureau"), responsableCode.trim()));
            }

            if (status != null) {
                p.add(cb.equal(root.get("status"), status));
            }

            if (dateFrom != null) {
                p.add(cb.greaterThanOrEqualTo(root.get("dateAffectation"), dateFrom));
            }

            if (dateTo != null) {
                p.add(cb.lessThanOrEqualTo(root.get("dateAffectation"), dateTo));
            }

            return cb.and(p.toArray(new Predicate[0]));
        };
    }
}
