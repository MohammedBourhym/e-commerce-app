package com.example.facturisation_service.service;

import com.example.facturisation_service.model.Bill;
import com.example.facturisation_service.model.ProductItem;
import com.example.facturisation_service.repository.BillRepository;
import com.example.facturisation_service.repository.ProductItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BillingService {
    private final BillRepository billRepository;
    private final ProductItemRepository productItemRepository;

    public BillingService(BillRepository billRepository, ProductItemRepository productItemRepository) {
        this.billRepository = billRepository;
        this.productItemRepository = productItemRepository;
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill saveBill(Bill bill) {
        return billRepository.save(bill);
    }

    public List<ProductItem> getAllProductItems() {
        return productItemRepository.findAll();
    }
}
