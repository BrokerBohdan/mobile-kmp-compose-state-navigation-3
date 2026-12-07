package ua.kpi.its.state

enum class EditScreenTestTag(val tag: String) {
    BaseSalaryInput("BaseSalaryInput"),
    ExperienceInput("ExperienceInput"),
    EfficiencyInput("EfficiencyInput"),
    GetSalaryButton("GetSalaryButton")
}

enum class ResultScreenTestTag(val tag: String) {
    ResultText("ResultText"),
    ResultImage("ResultImage"),
    ReturnButton("ReturnButton")
}
