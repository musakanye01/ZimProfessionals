package com.app.zimprofessionals.profile.bindings

import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R
import com.google.android.material.chip.Chip

@BindingAdapter("experienceLevel")
fun setExperienceLevel(chip: Chip, position: Int) {
    if (chip.id == R.id.chip_entry && position == 1) {
        checkChip(chip)
    } else if (chip.id == R.id.chip_mid && position == 2) {
        checkChip(chip)
    } else if (chip.id == R.id.chip_mid_to_senior && position == 3) {
        checkChip(chip)
    } else if (chip.id == R.id.chip_senior && position == 4) {
        checkChip(chip)
    }
}

@BindingAdapter("jobType")
fun setJobType(chip: Chip,position: Int){
    if (chip.id == R.id.chip_full_time && position == 1) {
        checkChip(chip)
    } else if (chip.id == R.id.chip_part_time && position == 2) {
        checkChip(chip)
    } else if (chip.id == R.id.chip_casual && position == 3) {
        checkChip(chip)
    } else if (chip.id == R.id.chip_project && position == 4) {
        checkChip(chip)
    }
}

private fun checkChip(chip: Chip) {
    if(chip.isEnabled) return
    chip.isEnabled = !chip.isEnabled
    chip.isChecked = chip.isEnabled
}
