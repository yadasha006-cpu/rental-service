package ru.student.rental.service;

import ru.student.rental.model.RentalContract;
import ru.student.rental.repository.RentalContractRepository;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Содержит бизнес-логику оформления аренды.
 */
public final class RentalService {

    private final RentalContractRepository repository;

    /**
     * Constructor Injection: конкретное хранилище передается извне.
     */
    public RentalService(RentalContractRepository repository) {
        this.repository = Objects.requireNonNull(repository, "Хранилище не может быть null");
    }

    public RentalContract createContract(RentalContract contract) {
        Objects.requireNonNull(contract, "Договор не может быть null");

        if (repository.findById(contract.id()).isPresent()) {
            throw new IllegalArgumentException(
                    "Договор с идентификатором " + contract.id() + " уже существует"
            );
        }

        if (!isPropertyAvailable(
                contract.property().id(),
                contract.startDate(),
                contract.endDate()
        )) {
            throw new IllegalStateException(
                    "Объект уже арендован в выбранный период"
            );
        }

        repository.save(contract);
        return contract;
    }

    public boolean isPropertyAvailable(long propertyId, LocalDate startDate, LocalDate endDate) {
        if (propertyId <= 0) {
            throw new IllegalArgumentException("Идентификатор объекта должен быть положительным");
        }
        Objects.requireNonNull(startDate, "Дата начала не может быть null");
        Objects.requireNonNull(endDate, "Дата окончания не может быть null");
        if (!startDate.isBefore(endDate)) {
            throw new IllegalArgumentException("Дата начала должна быть раньше даты окончания");
        }

        return repository.findByPropertyId(propertyId).stream()
                .noneMatch(contract -> contract.overlaps(startDate, endDate));
    }
}
