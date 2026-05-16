package com.smartbadge.employee.preference.dto;
import com.smartbadge.employee.preference.*;
import lombok.*;
import java.util.List;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class UpdatePreferenceRequest {
    private String userName, facetScore;
    private List<Widget>      widgets;
    private List<QuickAction> quickActions;
    private UserPreferences   preferences;
}
