package org.example.bai5.model;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Positive;
import org.example.bai5.annotation.AdultPriceMoreThanChildPriceValid;
import org.example.bai5.annotation.EndDateMoreThanStartDateValid;
import org.example.bai5.annotation.TourCodeValid;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@AdultPriceMoreThanChildPriceValid(message = "Giá vé người lớn phải lớn hơn giá trẻ con")
@EndDateMoreThanStartDateValid(message = "Ngày kết thúc phải lớn hơn ngày bắt đầu")
public class TourDTO {
    @TourCodeValid(message = "Mã tour không hợp lệ")
    private String tourCode;

    @Positive(message = "Giá vé phải lớn hơn 0")
    private Double adultPrice;

    @Positive(message = "Giá vé phải lớn hơn 0")
    private Double childPrice;

    @Future(message = "Ngày bắt đầu không phải ngày trong quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public TourDTO() {
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Double getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Double adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Double childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
