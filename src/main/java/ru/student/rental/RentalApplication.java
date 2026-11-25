package ru.student.rental;

import ru.student.rental.model.Owner;
import ru.student.rental.model.Property;
import ru.student.rental.model.RentalContract;
import ru.student.rental.model.Tenant;
import ru.student.rental.repository.InMemoryRentalContractRepository;
import ru.student.rental.repository.RentalContractRepository;
import ru.student.rental.service.RentalService;

import java.time.LocalDate;

/**
 * Точка сборки приложения и демонстрация основного сценария.
 */
public final class RentalApplication {

    private RentalApplication() {
    }

    public static void main(String[] args) {
        RentalContractRepository repository = new InMemoryRentalContractRepository();
        RentalService rentalService = new RentalService(repository);

        Owner owner = new Owner(1, "Анна Петрова");
        Property apartment = new Property(1, "Москва, ул. Тверская, д. 10", owner);
        Tenant tenant = new Tenant(1, "Иван Соколов");
        RentalContract contract = new RentalContract(
                1,
                apartment,
                tenant,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1)
        );

        rentalService.createContract(contract);
        System.out.printf(
                "Договор №%d оформлен: %s, арендатор %s, период %s — %s%n",
                contract.id(),
                contract.property().address(),
                contract.tenant().fullName(),
                contract.startDate(),
                contract.endDate()
        );
    }
}
