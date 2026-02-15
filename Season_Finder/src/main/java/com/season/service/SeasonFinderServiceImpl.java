package com.season.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.season.model.seasonInfo;

@Service
public class SeasonFinderServiceImpl implements ISeasonFinderService {

	
	@Override
	public seasonInfo findSeason(String country) {
		
		LocalDate today = LocalDate.now();
        int month = today.getMonthValue();
        int year = today.getYear();

        seasonInfo info = new seasonInfo();

        LocalDate startDate = null;
        LocalDate endDate = null;
        String seasonName = null;

        
        if ("India".equalsIgnoreCase(country)) {

            if (month >= 3 && month <= 5) {
                seasonName = "Summer";
                startDate = LocalDate.of(year, 3, 1);
                endDate = LocalDate.of(year, 5, 31);
            }
            else if (month >= 6 && month <= 9) {
                seasonName = "Rainy";
                startDate = LocalDate.of(year, 6, 1);
                endDate = LocalDate.of(year, 9, 30);
            }
            else {
                seasonName = "Winter";
                if (month >= 10) {
                    startDate = LocalDate.of(year, 10, 1);
                    endDate = LocalDate.of(year + 1, 2, 28);
                } else {
                    startDate = LocalDate.of(year - 1, 10, 1);
                    endDate = LocalDate.of(year, 2, 28);
                }
            }
        }
        
        
    
        else if ("USA".equalsIgnoreCase(country)) {

            if (month >= 3 && month <= 5) {
                seasonName = "Spring";
                startDate = LocalDate.of(year, 3, 1);
                endDate = LocalDate.of(year, 5, 31);
            }
            else if (month >= 6 && month <= 8) {
                seasonName = "Summer";
                startDate = LocalDate.of(year, 6, 1);
                endDate = LocalDate.of(year, 8, 31);
            }
            else if (month >= 9 && month <= 11) {
                seasonName = "Fall";
                startDate = LocalDate.of(year, 9, 1);
                endDate = LocalDate.of(year, 11, 30);
            }
            else {
                seasonName = "Winter";
                if (month == 12) {
                    startDate = LocalDate.of(year, 12, 1);
                    endDate = LocalDate.of(year + 1, 2, 28);
                } else {
                    startDate = LocalDate.of(year - 1, 12, 1);
                    endDate = LocalDate.of(year, 2, 28);
                }
            }
        }
        


        else if ("Australia".equalsIgnoreCase(country)) {

            if (month >= 3 && month <= 5) {
                seasonName = "Autumn";
                startDate = LocalDate.of(year, 3, 1);
                endDate = LocalDate.of(year, 5, 31);
            }
            else if (month >= 6 && month <= 8) {
                seasonName = "Winter";
                startDate = LocalDate.of(year, 6, 1);
                endDate = LocalDate.of(year, 8, 31);
            }
            else if (month >= 9 && month <= 11) {
                seasonName = "Spring";
                startDate = LocalDate.of(year, 9, 1);
                endDate = LocalDate.of(year, 11, 30);
            }
            else {
                seasonName = "Summer";
                if (month == 12) {
                    startDate = LocalDate.of(year, 12, 1);
                    endDate = LocalDate.of(year + 1, 2, 28);
                } else {
                    startDate = LocalDate.of(year - 1, 12, 1);
                    endDate = LocalDate.of(year, 2, 28);
                }
            }
        }

        long daysRemaining = ChronoUnit.DAYS.between(today, endDate);

        info.setSeasonName(seasonName);
        info.setStartDate(startDate);
        info.setEndDate(endDate);
        info.setDaysRemaining(daysRemaining);

        return info;
	}

}
