package com.example.raitha_varta.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [DailyTipEntity::class],
    version = 5,
    exportSchema = false
)
abstract class RaithaVartaDatabase : RoomDatabase() {

    abstract fun dailyTipDao(): DailyTipDao

    companion object {
        @Volatile private var INSTANCE: RaithaVartaDatabase? = null

        fun getInstance(context: Context): RaithaVartaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RaithaVartaDatabase::class.java,
                    "raitha_varta.db"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(object : Callback() {
                        override fun onOpen(db: SupportSQLiteDatabase) {
                            super.onOpen(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                val dao = getInstance(context).dailyTipDao()
                                if (dao.count() == 0) {
                                    seedDatabase(dao)
                                }
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private suspend fun seedDatabase(dao: DailyTipDao) {
            if (dao.count() > 0) return

            val tips = mutableListOf<DailyTipEntity>()

            // ─────────────────────────────────────────────────────────────────────────
            // 🌾 PADDY (ಭತ್ತ) - 10 Tips + 1 Success Story
            // ─────────────────────────────────────────────────────────────────────────
            tips.addAll(listOf(
                DailyTipEntity(
                    id = 1,
                    titleKannada = "ಬೀಜೋಪಚಾರ",
                    actionKannada = "ಬಿತ್ತನೆಗೆ ಮುಂಚೆ ಬೀಜಗಳನ್ನು ೧% ಕಾರ್ಬನ್ ಡೈಜಿಮ್ ದ್ರಾವಣದಲ್ಲಿ ೨೪ ಗಂಟೆ ನೆನೆಸಿಡಿ. ಇದರಿಂದ ಬೆಂಕಿ ರೋಗ ತಡೆಗಟ್ಟಬಹುದು.",
                    titleEnglish = "Seed Treatment",
                    actionEnglish = "Soak seeds in 1% Carbendazim solution for 24 hours before sowing to prevent blast disease.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    expertSourceKannada = "ಕೃಷಿ ವಿಜ್ಞಾನ ಕೇಂದ್ರ, ಮಂಡ್ಯ",
                    expertSourceEnglish = "KVK, Mandya",
                    suitableMonth = "June",
                    isGovernmentRecommended = true
                ),
                DailyTipEntity(
                    id = 2,
                    titleKannada = "ಸಾವಯವ ಗೊಬ್ಬರ",
                    actionKannada = "ಒಂದು ಎಕರೆಗೆ ೧೦ ಟನ್ ಕೊಟ್ಟಿಗೆ ಗೊಬ್ಬರ ಬಳಸಿ. ಇದು ಮಣ್ಣಿನ ಫಲವತ್ತತೆ ಮತ್ತು ನೀರು ಹಿಡಿದಿಡುವ ಶಕ್ತಿಯನ್ನು ಹೆಚ್ಚಿಸುತ್ತದೆ.",
                    titleEnglish = "Organic Manure",
                    actionEnglish = "Apply 10 tons of FYM per acre. It improves soil fertility and water-holding capacity.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "ORGANIC",
                    organicAlternative = "Use Green Manure (Daincha/Sunnhemp)",
                    estimatedBenefit = "20% higher yield"
                ),
                DailyTipEntity(
                    id = 3,
                    titleKannada = "ತುರ್ತು ಎಚ್ಚರಿಕೆ: ಕಂದು ಜಿಗಿ ಹುಳು",
                    actionKannada = "ಗದ್ದೆಯಲ್ಲಿ ಕಂದು ಜಿಗಿ ಹುಳು ಕಂಡರೆ ತಕ್ಷಣ ನೀರು ಬಸಿದು ಬಿಡಿ. ಪ್ರತಿ ಲೀಟರ್ ನೀರಿಗೆ ೦.೫ ಮಿ.ಲೀ ಇಮಿಡಾಕ್ಲೋಪ್ರಿಡ್ ಬೆರೆಸಿ ಸಿಂಪಡಿಸಿ.",
                    titleEnglish = "Urgent: Brown Plant Hopper",
                    actionEnglish = "If BPH is spotted, drain the water immediately. Spray Imidacloprid at 0.5 ml/L.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "WARNING",
                    priorityLevel = "URGENT",
                    warningNote = "Delay in spraying may lead to total crop loss."
                ),
                DailyTipEntity(
                    id = 4,
                    titleKannada = "ಶ್ರೀ ಪದ್ಧತಿ (SRI)",
                    actionKannada = "ಶ್ರೀ ಪದ್ಧತಿಯಲ್ಲಿ ೧೦-೧೨ ದಿನಗಳ ಸಸಿಗಳನ್ನು ನಾಟಿ ಮಾಡಿ. ಇದರಿಂದ ಕಡಿಮೆ ನೀರಿನಲ್ಲಿ ಹೆಚ್ಚಿನ ಇಳುವರಿ ಪಡೆಯಬಹುದು.",
                    titleEnglish = "SRI Method",
                    actionEnglish = "Transplant 10-12 day old seedlings in SRI method. Achieve higher yields with 40% less water.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true,
                    estimatedBenefit = "Save 40% water"
                ),
                DailyTipEntity(
                    id = 5,
                    titleKannada = "ಯಶಸ್ಸಿನ ಕಥೆ: ಭತ್ತದ ಸಾಗುವಳಿ",
                    actionKannada = "ಶ್ರೀ ಪದ್ಧತಿ ಅಳವಡಿಸಿ ಮಂಡ್ಯದ ಮಲ್ಲೇಶ್ ಅವರು ದಾಖಲೆ ಇಳುವರಿ ಪಡೆದಿದ್ದಾರೆ.",
                    titleEnglish = "Success Story: Paddy Cultivation",
                    actionEnglish = "Mr. Mallesh from Mandya achieved record yields using the SRI method.",
                    cropCategory = "PADDY",
                    imageResName = "farmer_photo",
                    dateLabel = "May 2026",
                    isSuccessStory = true,
                    farmerName = "Mallesh K.",
                    district = "ಮಂಡ್ಯ",
                    districtEnglish = "Mandya",
                    resultKannada = "ಎಕರೆಗೆ ೪೫ ಕ್ವಿಂಟಾಲ್ ಇಳುವರಿ ಪಡೆದು ₹೧.೫ ಲಕ್ಷ ಆದಾಯ ಗಳಿಸಿದರು.",
                    resultEnglish = "Harvested 45 quintals per acre and earned ₹1.5 Lakhs income.",
                    tipType = "SUCCESS",
                    followedTipKannada = "ಭತ್ತದ ಶ್ರೀ ಪದ್ಧತಿ ಮತ್ತು ಕಡಿಮೆ ನೀರಿನ ಬಳಕೆ",
                    followedTipEnglish = "SRI Method and Water Management"
                ),
                DailyTipEntity(
                    id = 6,
                    titleKannada = "ಸತುವು ಕೊರತೆ",
                    actionKannada = "ಎಲೆಗಳು ತುಕ್ಕು ಹಿಡಿದಂತೆ ಕಂಡರೆ ಅದು ಸತುವಿನ ಕೊರತೆ. ಎಕರೆಗೆ ೧೦ ಕೆ.ಜಿ ಜಿಂಕ್ ಸಲ್ಫೇಟ್ ಬಳಸಿ.",
                    titleEnglish = "Zinc Deficiency",
                    actionEnglish = "Rusty spots on leaves indicate Zinc deficiency. Apply 10 kg Zinc Sulphate per acre.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    expertSourceKannada = "ಕೃಷಿ ಇಲಾಖೆ, ಕರ್ನಾಟಕ",
                    expertSourceEnglish = "Dept of Agriculture, Karnataka"
                ),
                DailyTipEntity(
                    id = 7,
                    titleKannada = "ಕಳೆ ನಿರ್ವಹಣೆ",
                    actionKannada = "ನಾಟಿ ಮಾಡಿದ ೩-೫ ದಿನಗಳಲ್ಲಿ ಪ್ರೆಟಿಲಾಕ್ಲೋರ್ ೫೦೦ ಮಿ.ಲೀ ಎಕರೆಗೆ ಬಳಸಿ. ಕಳೆ ಬರದಂತೆ ತಡೆಯುತ್ತದೆ.",
                    titleEnglish = "Weed Management",
                    actionEnglish = "Apply Pretilachlor 500ml/acre within 3-5 days of transplanting to prevent weed growth.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    estimatedCost = "₹800 per acre"
                ),
                DailyTipEntity(
                    id = 8,
                    titleKannada = "ನೀರಾವರಿ ಹಂತ",
                    actionKannada = "ಹೂವಾಡುವ ಹಂತದಲ್ಲಿ ಗದ್ದೆಯಲ್ಲಿ ನೀರು ಕಡಿಮೆಯಾಗದಂತೆ ನೋಡಿಕೊಳ್ಳಿ. ಇದು ಕಾಳು ಕಟ್ಟಲು ಅತಿ ಮುಖ್ಯ.",
                    titleEnglish = "Critical Irrigation",
                    actionEnglish = "Ensure adequate water during the flowering stage. It is crucial for grain filling.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    priorityLevel = "HIGH"
                ),
                DailyTipEntity(
                    id = 9,
                    titleKannada = "ಎಲೆ ಸುರುಳಿ ಹುಳು",
                    actionKannada = "ಎಲೆಗಳು ಸುರುಳಿಯಾದಂತೆ ಕಂಡರೆ ೧ ಎಕರೆಗೆ ೪೦೦ ಮಿ.ಲೀ ಕ್ವಿನಾಲ್ ಫಾಸ್ ಸಿಂಪಡಿಸಿ.",
                    titleEnglish = "Leaf Folder Pest",
                    actionEnglish = "If leaves are rolled, spray 400ml Quinalphos per acre.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    sprayIntervalDays = 15
                ),
                DailyTipEntity(
                    id = 10,
                    titleKannada = "ಸಮಗ್ರ ಪೋಷಕಾಂಶ",
                    actionKannada = "ಸಾರಜನಕ ಗೊಬ್ಬರವನ್ನು (ಯೂರಿಯಾ) ಮೂರು ಕಂತುಗಳಲ್ಲಿ ನೀಡಿ. ಒಂದೇ ಬಾರಿ ಹಾಕುವುದರಿಂದ ರೋಗ ಬರಬಹುದು.",
                    titleEnglish = "Nutrient Balance",
                    actionEnglish = "Apply Urea in three split doses. One-time application increases pest risk.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true
                ),
                DailyTipEntity(
                    id = 11,
                    titleKannada = "ಕೊಯ್ಲು ಸಮಯ",
                    actionKannada = "ತೆನೆಯಲ್ಲಿನ ೯೦% ಕಾಳುಗಳು ಹೊಂಬಣ್ಣಕ್ಕೆ ತಿರುಗಿದಾಗ ಕೊಯ್ಲು ಮಾಡಿ. ಅತಿಯಾದ ಒಣಗುವಿಕೆ ಬೇಡ.",
                    titleEnglish = "Harvest Timing",
                    actionEnglish = "Harvest when 90% of grains turn golden yellow. Avoid over-drying in the field.",
                    cropCategory = "PADDY",
                    imageResName = "crop_paddy",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    suitableMonth = "November"
                )
            ))

            // ─────────────────────────────────────────────────────────────────────────
            // 🌴 ARECA (ಅಡಿಕೆ) - 10 Tips + 1 Success Story
            // ─────────────────────────────────────────────────────────────────────────
            tips.addAll(listOf(
                DailyTipEntity(
                    id = 12,
                    titleKannada = "ಕೊಳೆ ರೋಗ ತಡೆ",
                    actionKannada = "ಮಳೆಗಾಲ ಆರಂಭಕ್ಕೆ ಮುಂಚೆ ೧% ಬೋರ್ಡೋ ದ್ರಾವಣವನ್ನು ಗೊಂಚಲುಗಳಿಗೆ ಸಿಂಪಡಿಸಿ.",
                    titleEnglish = "Rot Disease Prevention",
                    actionEnglish = "Spray 1% Bordeaux mixture on bunches before the onset of monsoon.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true,
                    suitableMonth = "June",
                    priorityLevel = "URGENT"
                ),
                DailyTipEntity(
                    id = 13,
                    titleKannada = "ಬೇರು ಹುಳು ನಿಯಂತ್ರಣ",
                    actionKannada = "ಅಗೆದ ಗುಂಡಿಗಳಿಗೆ ೨೫ ಗ್ರಾಂ ಫೋರೇಟ್ ಕಾಳುಗಳನ್ನು ಹಾಕಿ ಮುಚ್ಚಿ. ಇದು ಬೇರು ತಿನ್ನುವ ಹುಳು ತಡೆಯುತ್ತದೆ.",
                    titleEnglish = "Root Grub Control",
                    actionEnglish = "Apply 25g Phorate granules per palm in the root zone to control root grubs.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    estimatedCost = "₹20 per palm"
                ),
                DailyTipEntity(
                    id = 14,
                    titleKannada = "ಬೇವಿನ ಹಿಂಡಿ ಬಳಕೆ",
                    actionKannada = "ಪ್ರತಿ ಮರಕ್ಕೆ ವರ್ಷಕ್ಕೆ ೨ ಕೆ.ಜಿ ಬೇವಿನ ಹಿಂಡಿ ನೀಡಿ. ಇದು ಮಣ್ಣಿನ ಕೀಟಗಳನ್ನು ನಿಯಂತ್ರಿಸುತ್ತದೆ.",
                    titleEnglish = "Neem Cake Usage",
                    actionEnglish = "Provide 2 kg Neem cake per tree annually. It controls soil-borne pests naturally.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "ORGANIC",
                    organicAlternative = "Neem Oil Drenching"
                ),
                DailyTipEntity(
                    id = 15,
                    titleKannada = "ಯಶಸ್ಸಿನ ಕಥೆ: ಹನಿ ನೀರಾವರಿ",
                    actionKannada = "ಶಿವಮೊಗ್ಗದ ಸುರೇಶ್ ಅವರು ಹನಿ ನೀರಾವರಿ ಬಳಸಿ ಅಡಿಕೆಯಲ್ಲಿ ಅತ್ಯುತ್ತಮ ಲಾಭ ಪಡೆದಿದ್ದಾರೆ.",
                    titleEnglish = "Success Story: Drip Irrigation",
                    actionEnglish = "Mr. Suresh from Shimoga optimized areca yield using advanced drip irrigation.",
                    cropCategory = "ARECA",
                    imageResName = "farmer_photo_2",
                    dateLabel = "May 2026",
                    isSuccessStory = true,
                    farmerName = "Suresh Bhat",
                    district = "ಶಿವಮೊಗ್ಗ",
                    districtEnglish = "Shimoga",
                    resultKannada = "ನೀರಿನ ಉಳಿತಾಯದ ಜೊತೆಗೆ ಇಳುವರಿ ೩೦% ಹೆಚ್ಚಾಗಿದೆ.",
                    resultEnglish = "Yield increased by 30% alongside significant water savings.",
                    tipType = "SUCCESS",
                    followedTipKannada = "ಹನಿ ನೀರಾವರಿ ಮತ್ತು ನೀರಿನ ನಿರ್ವಹಣೆ",
                    followedTipEnglish = "Drip Irrigation and Water Optimization"
                ),
                DailyTipEntity(
                    id = 16,
                    titleKannada = "ಗೊಬ್ಬರದ ಪ್ರಮಾಣ",
                    actionKannada = "ಮರಕ್ಕೆ ವರ್ಷಕ್ಕೆ ೧೦೦:೪೦:೧೪೦ ಗ್ರಾಂ ಎನ್.ಪಿ.ಕೆ ಗೊಬ್ಬರವನ್ನು ಎರಡು ಕಂತುಗಳಲ್ಲಿ ನೀಡಿ.",
                    titleEnglish = "Fertilizer Dosage",
                    actionEnglish = "Apply 100:40:140g NPK per tree in two split doses (Pre and Post Monsoon).",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    expertSourceKannada = "ತೋಟಗಾರಿಕೆ ಇಲಾಖೆ",
                    expertSourceEnglish = "Dept of Horticulture"
                ),
                DailyTipEntity(
                    id = 17,
                    titleKannada = "ಅಂತರ ಬೆಳೆ: ಕಾಳುಮೆಣಸು",
                    actionKannada = "ಅಡಿಕೆ ಮರಗಳಲ್ಲಿ ಕಾಳುಮೆಣಸು ಹಬ್ಬಿಸಿ. ಇದು ರೈತರಿಗೆ ಹೆಚ್ಚುವರಿ ಆದಾಯದ ಮೂಲವಾಗಿದೆ.",
                    titleEnglish = "Intercropping: Pepper",
                    actionEnglish = "Grow black pepper as an intercrop on areca palms for additional sustainable income.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    estimatedBenefit = "Extra ₹50,000/acre"
                ),
                DailyTipEntity(
                    id = 18,
                    titleKannada = "ಎಚ್ಚರಿಕೆ: ಹಳದಿ ಎಲೆ ರೋಗ",
                    actionKannada = "ಮರಗಳಲ್ಲಿ ಎಲೆ ಹಳದಿಯಾಗುತ್ತಿದ್ದರೆ ತಕ್ಷಣ ತಜ್ಞರ ಸಲಹೆ ಪಡೆಯಿರಿ. ರೋಗ ಪೀಡಿತ ಮರಗಳನ್ನು ಬೇರ್ಪಡಿಸಿ.",
                    titleEnglish = "Warning: Yellow Leaf Disease",
                    actionEnglish = "If leaves turn yellow, seek expert advice immediately. Isolate affected palms.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "WARNING",
                    priorityLevel = "HIGH",
                    warningNote = "Contagious disease, handle with care."
                ),
                DailyTipEntity(
                    id = 19,
                    titleKannada = "ಮಣ್ಣು ಪರೀಕ್ಷೆ",
                    actionKannada = "ಮೂರು ವರ್ಷಕ್ಕೊಮ್ಮೆ ಮಣ್ಣು ಪರೀಕ್ಷೆ ಮಾಡಿಸಿ. ಮಣ್ಣಿನ ಪಿ.ಎಚ್ (pH) ಸಮತೋಲನಕ್ಕೆ ಸುಣ್ಣ ಬಳಸಿ.",
                    titleEnglish = "Soil Testing",
                    actionEnglish = "Test soil every three years. Use lime to balance soil pH if acidic.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true
                ),
                DailyTipEntity(
                    id = 20,
                    titleKannada = "ಮೈಕ್ರೋ ನ್ಯೂಟ್ರಿಯೆಂಟ್",
                    actionKannada = "ಎಕರೆಗೆ ೫ ಕೆ.ಜಿ ಮೈಕ್ರೋ ನ್ಯೂಟ್ರಿಯೆಂಟ್ ಮಿಶ್ರಣ ನೀಡಿ. ಇದು ಅಡಿಕೆ ಕಾಯಿ ಉದುರುವುದನ್ನು ತಡೆಯುತ್ತದೆ.",
                    titleEnglish = "Micronutrients",
                    actionEnglish = "Apply 5 kg micronutrient mixture per acre to prevent premature nut dropping.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "TIP"
                ),
                DailyTipEntity(
                    id = 21,
                    titleKannada = "ಸೋಗೆ ಒಣಗುವಿಕೆ",
                    actionKannada = "ಬೇಸಿಗೆಯಲ್ಲಿ ಮರದ ಬುಡಕ್ಕೆ ಮಲ್ಚಿಂಗ್ (ಹೊದಿಕೆ) ಮಾಡಿ. ಇದು ಮಣ್ಣಿನ ತೇವಾಂಶವನ್ನು ಕಾಪಾಡುತ್ತದೆ.",
                    titleEnglish = "Leaf Scorch",
                    actionEnglish = "Mulch the base of trees in summer to retain soil moisture and prevent leaf scorch.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "ORGANIC",
                    weatherRecommendation = "High temperature alert"
                ),
                DailyTipEntity(
                    id = 22,
                    titleKannada = "ಬಸಿಗಾಲುವೆ ವ್ಯವಸ್ಥೆ",
                    actionKannada = "ತೋಟದಲ್ಲಿ ನೀರು ನಿಲ್ಲದಂತೆ ಬಸಿಗಾಲುವೆಗಳನ್ನು ಮಾಡಿ. ಅತಿಯಾದ ನೀರು ಬೇರು ಕೊಳೆಯಲು ಕಾರಣವಾಗುತ್ತದೆ.",
                    titleEnglish = "Drainage System",
                    actionEnglish = "Maintain proper drainage to prevent waterlogging, which causes root rot.",
                    cropCategory = "ARECA",
                    imageResName = "crop_areca",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    priorityLevel = "HIGH"
                )
            ))

            // ─────────────────────────────────────────────────────────────────────────
            // 🥥 COCONUT (ತೆಂಗು) - 10 Tips + 1 Success Story
            // ─────────────────────────────────────────────────────────────────────────
            tips.addAll(listOf(
                DailyTipEntity(
                    id = 23,
                    titleKannada = "ಕೆಂಪು ಮೂತಿ ಹುಳು",
                    actionKannada = "ಮರದ ಕಾಂಡದಲ್ಲಿ ರಂಧ್ರ ಕಂಡರೆ ಸೋಜಿನಾಲ್ ಚುಚ್ಚುಮದ್ದಿನ ಮೂಲಕ ಹುಳುಗಳನ್ನು ನಿಯಂತ್ರಿಸಿ.",
                    titleEnglish = "Red Palm Weevil",
                    actionEnglish = "If holes are found in the trunk, inject Sojinal to control the weevils.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    priorityLevel = "URGENT",
                    warningNote = "Can kill the palm within weeks."
                ),
                DailyTipEntity(
                    id = 24,
                    titleKannada = "ಬೋರಾನ್ ಕೊರತೆ",
                    actionKannada = "ಕಾಯಿಗಳು ಸಣ್ಣದಾಗಿ ಸೀಳುತ್ತಿದ್ದರೆ ಬೋರಾನ್ ಕೊರತೆ ಎಂದರ್ಥ. ಪ್ರತಿ ಮರಕ್ಕೆ ೫೦ ಗ್ರಾಂ ಬೋರಾಕ್ಸ್ ನೀಡಿ.",
                    titleEnglish = "Boron Deficiency",
                    actionEnglish = "Splitting of young nuts indicates Boron deficiency. Apply 50g Borax per palm.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    estimatedCost = "₹15 per tree"
                ),
                DailyTipEntity(
                    id = 25,
                    titleKannada = "ಜಿಪಿ-೧ ಸಸ್ಯಹಾರಿ ಮಿಟ್ಟೆ",
                    actionKannada = "ಮಿಟ್ಟೆ ಕಾಟ ತಡೆಯಲು ಬೇವಿನ ಎಣ್ಣೆ ೫ ಮಿ.ಲೀ ಪ್ರತಿ ಲೀಟರ್ ನೀರಿಗೆ ಬೆರೆಸಿ ಸಿಂಪಡಿಸಿ.",
                    titleEnglish = "Slug Caterpillar",
                    actionEnglish = "To control caterpillar attacks, spray Neem oil at 5ml/L.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "ORGANIC",
                    organicAlternative = "Light traps at night"
                ),
                DailyTipEntity(
                    id = 26,
                    titleKannada = "ಯಶಸ್ಸಿನ ಕಥೆ: ತೆಂಗಿನಲ್ಲಿ ಮೌಲ್ಯವರ್ಧನೆ",
                    actionKannada = "ತುಮಕೂರಿನ ಸವಿತಾ ಅವರು ತೆಂಗಿನ ನಾರಿನಿಂದ ಮೌಲ್ಯವರ್ಧಿತ ವಸ್ತುಗಳನ್ನು ತಯಾರಿಸಿ ಯಶಸ್ವಿಯಾಗಿದ್ದಾರೆ.",
                    titleEnglish = "Success Story: Value Addition",
                    actionEnglish = "Ms. Savitha from Tumakuru succeeded by making value-added products from coconut coir.",
                    cropCategory = "COCONUT",
                    imageResName = "farmer_photo",
                    dateLabel = "May 2026",
                    isSuccessStory = true,
                    farmerName = "Savitha H.M.",
                    district = "ತುಮಕೂರು",
                    districtEnglish = "Tumakuru",
                    resultKannada = "ಮಹಿಳಾ ಗುಂಪಿನ ಮೂಲಕ ತಿಂಗಳಿಗೆ ₹೪೦,೦೦೦ ಲಾಭ ಪಡೆಯುತ್ತಿದ್ದಾರೆ.",
                    resultEnglish = "Earning ₹40,000 monthly profit through a local women's self-help group.",
                    tipType = "SUCCESS",
                    followedTipKannada = "ತೆಂಗಿನ ನಾರಿನ ಮೌಲ್ಯವರ್ಧಿತ ವಸ್ತುಗಳು",
                    followedTipEnglish = "Value Addition and Coir Processing"
                ),
                DailyTipEntity(
                    id = 27,
                    titleKannada = "ಬುಡಕ್ಕೆ ಹೊದಿಕೆ",
                    actionKannada = "ತೆಂಗಿನ ಗರಿಗಳನ್ನು ಬುಡದಲ್ಲಿ ಹರಡುವುದರಿಂದ ತೇವಾಂಶ ಉಳಿಯುತ್ತದೆ ಮತ್ತು ಕಳೆ ನಿಯಂತ್ರಣವಾಗುತ್ತದೆ.",
                    titleEnglish = "Mulching with Fronds",
                    actionEnglish = "Spreading coconut fronds around the base conserves moisture and suppresses weeds.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "ORGANIC",
                    weatherRecommendation = "Avoid during peak monsoon"
                ),
                DailyTipEntity(
                    id = 28,
                    titleKannada = "ತೇವಾಂಶ ರಕ್ಷಣೆ",
                    actionKannada = "ಬೇಸಿಗೆಯಲ್ಲಿ ಪ್ರತಿ ಮರಕ್ಕೆ ವಾರಕ್ಕೆ ೨ ಬಾರಿ ೪೦-೫೦ ಲೀಟರ್ ನೀರು ನೀಡಿ.",
                    titleEnglish = "Moisture Protection",
                    actionEnglish = "During summer, provide 40-50 liters of water twice a week per palm.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    priorityLevel = "HIGH"
                ),
                DailyTipEntity(
                    id = 29,
                    titleKannada = "ಎಚ್ಚರಿಕೆ: ನುಸಿ ರೋಗ",
                    actionKannada = "ನುಸಿ ರೋಗ ಕಂಡರೆ ಎಕರೆಗೆ ೫೦೦ ಮಿ.ಲೀ ಡೈಕೋಫಾಲ್ ಸಿಂಪಡಿಸಿ. ಕೊಯ್ಲಿಗೆ ಮುಂಚೆ ೧೫ ದಿನ ಇರಲಿ.",
                    titleEnglish = "Warning: Mite Disease",
                    actionEnglish = "For mite control, spray 500ml Dicofol per acre. Observe 15-day pre-harvest interval.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "WARNING",
                    sprayIntervalDays = 20
                ),
                DailyTipEntity(
                    id = 30,
                    titleKannada = "ಉಪ್ಪು ಬಳಕೆ",
                    actionKannada = "ಮರಕ್ಕೆ ವರ್ಷಕ್ಕೆ ೧ ಕೆ.ಜಿ ಉಪ್ಪು ನೀಡುವುದರಿಂದ ಎಲೆಗಳು ಹಸಿರಾಗಿರುತ್ತವೆ ಮತ್ತು ಇಳುವರಿ ಹೆಚ್ಚುತ್ತದೆ.",
                    titleEnglish = "Common Salt Application",
                    actionEnglish = "Applying 1 kg common salt per tree annually keeps leaves green and boosts yield.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true,
                    estimatedBenefit = "15% yield increase"
                ),
                DailyTipEntity(
                    id = 31,
                    titleKannada = "ಸಸಿ ನಾಟಿ ಅಂತರ",
                    actionKannada = "ತೆಂಗಿನ ಸಸಿಗಳ ನಡುವೆ ೭.೫ ಮೀಟರ್ ಅಂತರವಿರಲಿ. ಇದು ಉತ್ತಮ ಬೆಳವಣಿಗೆಗೆ ಸಹಕಾರಿ.",
                    titleEnglish = "Planting Spacing",
                    actionEnglish = "Maintain 7.5 meters spacing between coconut seedlings for optimal growth and sunlight.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    expertSourceKannada = "ಕೇಂದ್ರೀಯ ತೋಟದ ಬೆಳೆಗಳ ಸಂಶೋಧನಾ ಸಂಸ್ಥೆ",
                    expertSourceEnglish = "CPCRI, Kasaragod"
                ),
                DailyTipEntity(
                    id = 32,
                    titleKannada = "ರೈನೋಸೆರಸ್ ಜೀರುಂಡೆ",
                    actionKannada = "ಗರಿಗಳಲ್ಲಿ 'V' ಆಕಾರದ ಕತ್ತರಿ ಗುರುತು ಕಂಡರೆ ಅದು ಜೀರುಂಡೆ ದಾಳಿ. ಬುಡದಲ್ಲಿ ಬೇವಿನ ಹಿಂಡಿ ಬಳಸಿ.",
                    titleEnglish = "Rhinoceros Beetle",
                    actionEnglish = "V-shaped cuts on fronds indicate beetle attack. Use Neem cake at the base.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "TIP"
                ),
                DailyTipEntity(
                    id = 33,
                    titleKannada = "ಸಮಗ್ರ ಗೊಬ್ಬರ ನಿರ್ವಹಣೆ",
                    actionKannada = "ಜೂನ್ ತಿಂಗಳಲ್ಲಿ ೫೦ ಕೆ.ಜಿ ಕೊಟ್ಟಿಗೆ ಗೊಬ್ಬರ ಮತ್ತು ಎನ್.ಪಿ.ಕೆ ಗೊಬ್ಬರ ನೀಡಿ.",
                    titleEnglish = "Integrated Nutrition",
                    actionEnglish = "Apply 50 kg FYM along with NPK fertilizers in June for vigorous growth.",
                    cropCategory = "COCONUT",
                    imageResName = "crop_coconut",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true,
                    suitableMonth = "June"
                )
            ))

            // ─────────────────────────────────────────────────────────────────────────
            // 🍅 TOMATO (ಟೊಮೆಟೊ) - 10 Tips + 1 Success Story
            // ─────────────────────────────────────────────────────────────────────────
            tips.addAll(listOf(
                DailyTipEntity(
                    id = 34,
                    titleKannada = "ಸಸಿ ಮಡಿ ತಯಾರಿಕೆ",
                    actionKannada = "ಸಸಿ ಮಡಿಯನ್ನು ಪ್ಲಾಸ್ಟಿಕ್ ಹೊದಿಕೆಯಿಂದ ಮುಚ್ಚಿ (ಸೌರೀಕರಣ). ಮಣ್ಣಿನ ರೋಗಗಳನ್ನು ತಡೆಯುತ್ತದೆ.",
                    titleEnglish = "Nursery Solarization",
                    actionEnglish = "Cover the nursery beds with plastic sheets (Solarization) to kill soil-borne pathogens.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true,
                    estimatedBenefit = "Healthy seedlings"
                ),
                DailyTipEntity(
                    id = 35,
                    titleKannada = "ಹನಿ ನೀರಾವರಿ ಮತ್ತು ಮಲ್ಚಿಂಗ್",
                    actionKannada = "ಕಪ್ಪು ಪ್ಲಾಸ್ಟಿಕ್ ಮಲ್ಚಿಂಗ್ ಬಳಸಿ. ಇದು ಕಳೆಯನ್ನು ತಡೆಯುತ್ತದೆ ಮತ್ತು ಇಳುವರಿಯನ್ನು ೪೦% ಹೆಚ್ಚಿಸುತ್ತದೆ.",
                    titleEnglish = "Drip and Mulching",
                    actionEnglish = "Use black plastic mulch. It prevents weeds and increases yield by 40%.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    estimatedCost = "₹15,000 per acre",
                    priorityLevel = "HIGH"
                ),
                DailyTipEntity(
                    id = 36,
                    titleKannada = "ಎಲೆ ಮುದುರು ರೋಗ (ವೈರಸ್)",
                    actionKannada = "ಬಿಳಿ ನೊಣದಿಂದ ಈ ರೋಗ ಹರಡುತ್ತದೆ. ಹಳದಿ ಅಂಟು ಬಲೆಗಳನ್ನು ಎಕರೆಗೆ ೨೦ ಅಳವಡಿಸಿ.",
                    titleEnglish = "Leaf Curl Virus",
                    actionEnglish = "Spread by whiteflies. Install 20 yellow sticky traps per acre to control them.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "ORGANIC",
                    organicAlternative = "Yellow sticky traps",
                    warningNote = "Early detection is key."
                ),
                DailyTipEntity(
                    id = 37,
                    titleKannada = "ಯಶಸ್ಸಿನ ಕಥೆ: ಸಮಗ್ರ ಕೀಟ ನಿರ್ವಹಣೆ",
                    actionKannada = "ಕೋಲಾರದ ಗೋಪಾಲ್ ಅವರು ಕಡಿಮೆ ಕೀಟನಾಶಕ ಬಳಸಿ ಟೊಮೆಟೊದಲ್ಲಿ ಹೆಚ್ಚಿನ ಲಾಭ ಗಳಿಸಿದ್ದಾರೆ.",
                    titleEnglish = "Success Story: Integrated IPM",
                    actionEnglish = "Mr. Gopal from Kolar earned massive profits using minimal pesticides via IPM.",
                    cropCategory = "TOMATO",
                    imageResName = "farmer_photo_2",
                    dateLabel = "May 2026",
                    isSuccessStory = true,
                    farmerName = "Gopal Gowda",
                    district = "ಕೋಲಾರ",
                    districtEnglish = "Kolar",
                    resultKannada = "ಒಂದು ಋತುವಿನಲ್ಲಿ ₹೫ ಲಕ್ಷ ನಿವ್ವಳ ಲಾಭ ಪಡೆದಿದ್ದಾರೆ.",
                    resultEnglish = "Achieved ₹5 Lakhs net profit in a single season.",
                    tipType = "SUCCESS",
                    followedTipKannada = "ಸಮಗ್ರ ಕೀಟ ನಿರ್ವಹಣೆ (IPM) ಕ್ರಮಗಳು",
                    followedTipEnglish = "Integrated Pest Management (IPM)"
                ),
                DailyTipEntity(
                    id = 38,
                    titleKannada = "ತುರ್ತು: ಬೇಗನೆ ಬರುವ ಮಚ್ಚೆ ರೋಗ",
                    actionKannada = "ಎಲೆಗಳ ಮೇಲೆ ಕಂದು ಬಣ್ಣದ ಉಂಗುರಾಕಾರದ ಮಚ್ಚೆ ಕಂಡರೆ ತಕ್ಷಣ ಮ್ಯಾಂಕೋಜೆಬ್ ಸಿಂಪಡಿಸಿ.",
                    titleEnglish = "Urgent: Early Blight",
                    actionEnglish = "If brown circular spots appear on leaves, spray Mancozeb (2g/L) immediately.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "WARNING",
                    priorityLevel = "URGENT",
                    weatherRecommendation = "High humidity warning"
                ),
                DailyTipEntity(
                    id = 39,
                    titleKannada = "ಬೆಳೆ ಪರಿವರ್ತನೆ",
                    actionKannada = "ಟೊಮೆಟೊ ಬೆಳೆದ ಜಾಗದಲ್ಲಿ ತಕ್ಷಣ ಆಲೂಗಡ್ಡೆ ಅಥವಾ ಮೆಣಸಿನಕಾಯಿ ಬೆಳೆಯಬೇಡಿ. ಕೃಷಿ ಚಕ್ರ ಪಾಲಿಸಿ.",
                    titleEnglish = "Crop Rotation",
                    actionEnglish = "Avoid planting Potato or Chilli after Tomato. Follow a proper crop rotation cycle.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "GOVT",
                    isGovernmentRecommended = true
                ),
                DailyTipEntity(
                    id = 40,
                    titleKannada = "ಬೋರಾನ್ ಸ್ಪ್ರೇ",
                    actionKannada = "ಹಣ್ಣು ಸೀಳುವುದನ್ನು ತಡೆಯಲು ಹೂವಾಡುವ ಹಂತದಲ್ಲಿ ೦.೫ ಗ್ರಾಂ ಬೋರಾಕ್ಸ್ ಸಿಂಪಡಿಸಿ.",
                    titleEnglish = "Boron Spray",
                    actionEnglish = "Spray 0.5g/L Borax during flowering to prevent fruit cracking.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    sprayIntervalDays = 10
                ),
                DailyTipEntity(
                    id = 41,
                    titleKannada = "ಸಸಿಗಳಿಗೆ ಆಸರೆ (Staking)",
                    actionKannada = "ಗಿಡಗಳಿಗೆ ಬಿದಿರಿನ ಕೋಲುಗಳಿಂದ ಆಸರೆ ನೀಡಿ. ಹಣ್ಣುಗಳು ಮಣ್ಣಿಗೆ ತಾಗದಂತೆ ನೋಡಿ.",
                    titleEnglish = "Staking Support",
                    actionEnglish = "Provide bamboo stake support to plants. Keep fruits away from soil contact.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    priorityLevel = "HIGH"
                ),
                DailyTipEntity(
                    id = 42,
                    titleKannada = "ಕ್ಯಾಲ್ಸಿಯಂ ಕೊರತೆ",
                    actionKannada = "ಹಣ್ಣಿನ ಅಡಿಭಾಗ ಕೊಳೆಯುತ್ತಿದ್ದರೆ (BER) ಅದು ಕ್ಯಾಲ್ಸಿಯಂ ಕೊರತೆ. ಕ್ಯಾಲ್ಸಿಯಂ ನೈಟ್ರೇಟ್ ಬಳಸಿ.",
                    titleEnglish = "Calcium Deficiency",
                    actionEnglish = "Blossom End Rot (BER) indicates Calcium deficiency. Use Calcium Nitrate.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    expertSourceKannada = "ಭಾರತೀಯ ತೋಟಗಾರಿಕಾ ಸಂಶೋಧನಾ ಸಂಸ್ಥೆ",
                    expertSourceEnglish = "IIHR, Bengaluru"
                ),
                DailyTipEntity(
                    id = 43,
                    titleKannada = "ಅಂತರ ಬೆಳೆ: ಚೆಂಡು ಹೂ",
                    actionKannada = "ಟೊಮೆಟೊ ಸುತ್ತ ಚೆಂಡು ಹೂ ಬೆಳೆಸಿ. ಇದು ನಮಟೋಡ್ (ಬೇರು ಗಂಟು) ರೋಗ ತಡೆಯುತ್ತದೆ.",
                    titleEnglish = "Intercropping: Marigold",
                    actionEnglish = "Grow Marigold around Tomato to act as a trap crop for nematodes.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "ORGANIC",
                    organicAlternative = "Marigold trap crop"
                ),
                DailyTipEntity(
                    id = 44,
                    titleKannada = "ಕೊಯ್ಲು ಮತ್ತು ಪ್ಯಾಕಿಂಗ್",
                    actionKannada = "ಹಣ್ಣುಗಳನ್ನು ತಣ್ಣನೆಯ ಸಮಯದಲ್ಲಿ ಕೊಯ್ಲು ಮಾಡಿ. ಪ್ಲಾಸ್ಟಿಕ್ ಕ್ರೇಟ್ ಬಳಸಿ ಸಾಗಿಸಿ.",
                    titleEnglish = "Harvest and Packing",
                    actionEnglish = "Harvest fruits during cool hours. Use plastic crates for transportation to avoid bruising.",
                    cropCategory = "TOMATO",
                    imageResName = "crop_tomato",
                    dateLabel = "May 2026",
                    tipType = "TIP",
                    suitableMonth = "Year-round"
                )
            ))

            dao.insertAll(tips)
        }
    }
}
