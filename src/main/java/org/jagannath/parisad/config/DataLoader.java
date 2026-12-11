package org.jagannath.parisad.config;

import org.jagannath.parisad.model.ActivityPhoto;
import org.jagannath.parisad.model.AuthDocument;
import org.jagannath.parisad.model.CityChapter;
import org.jagannath.parisad.repository.ActivityPhotoRepository;
import org.jagannath.parisad.repository.AuthDocumentRepository;
import org.jagannath.parisad.repository.CityChapterRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * Seeds the database on startup with all 18 Odisha regional chapters
 * and curated devotional photo catalogue entries.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final CityChapterRepository chapterRepository;
    private final ActivityPhotoRepository photoRepository;
    private final AuthDocumentRepository documentRepository;

    public DataLoader(CityChapterRepository chapterRepository, 
                      ActivityPhotoRepository photoRepository,
                      AuthDocumentRepository documentRepository) {
        this.chapterRepository = chapterRepository;
        this.photoRepository = photoRepository;
        this.documentRepository = documentRepository;
    }

    @Override
    public void run(String... args) {
        chapterRepository.findByCityKey("malkangiri").ifPresent(ch -> {
            if (ch.getPhotoCount() != 14) {
                ch.setPhotoCount(14);
                chapterRepository.save(ch);
            }
        });
        chapterRepository.findByCityKey("balasore").ifPresent(ch -> {
            if (ch.getPhotoCount() != 4) {
                ch.setPhotoCount(4);
                ch.setActivities(Arrays.asList(
                    "Administrative coordination & patronization of Balasore district folk artistes",
                    "Khirachora Gopinath Kshetra Grand Nagar Sankirtan & Remuna Parikrama",
                    "Coastal fishermen community Annadan & devotional welfare seva",
                    "Preservation of northern Odisha Vaishnava kirtan & traditional pala heritage"
                ));
                chapterRepository.save(ch);
            }
        });
        chapterRepository.findByCityKey("puri").ifPresent(ch -> {
            if (ch.getPhotoCount() != 15) {
                ch.setPhotoCount(15);
                chapterRepository.save(ch);
            }
        });
        chapterRepository.findByCityKey("sambalpur").ifPresent(ch -> {
            if (ch.getPhotoCount() != 3) {
                ch.setPhotoCount(3);
                ch.setActivities(Arrays.asList(
                    "Administrative coordination & patronization of traditional Sambalpuri folk artistes",
                    "Paschima Odisha Grand Kirtan Samavesh (50+ Village Mandalis)",
                    "Free training camps for youth in traditional Mridanga (Khol) & Jhanja",
                    "Gramin Seva Yatra, women kirtan mandali empowerment & evening sanskar camps"
                ));
                chapterRepository.save(ch);
            }
        });
        chapterRepository.findByCityKey("koraput").ifPresent(ch -> {
            if (ch.getPhotoCount() != 8) {
                ch.setPhotoCount(8);
                ch.setActivities(Arrays.asList(
                    "District Level Sankirtan and Loka Kala Mahasamabesa at Jeypore Dussehra Padia",
                    "Grand Nagar Sankirtan Shobhayatra from Jeypore Jagannath Mandir with 14 blocks",
                    "Preservation of tribal folk arts, Chadeia-Chadeiani dance, and indigenous music",
                    "Felicitation of traditional kirtan acharyas and musical instrument distribution"
                ));
                chapterRepository.save(ch);
            }
        });
        chapterRepository.findByCityKey("khordha").ifPresent(ch -> {
            if (ch.getPhotoCount() != 4) {
                ch.setPhotoCount(4);
                ch.setActivities(Arrays.asList(
                    "Cultural Sankirtan & Lok Kala performance at 8th Odisha State Book Fair, Exhibition Ground (04/12/2026)",
                    "Weekly Central Harinam Prabhat Pheri & Sankirtan rally across Bhubaneswar-Khordha",
                    "Statutory coordination with Police Commissionerate & Govt. of India MoSJ&E",
                    "Srimad Bhagavad Gita & Bhagavata discourses for college youth"
                ));
                chapterRepository.save(ch);
            }
        });
                chapterRepository.findByCityKey("nabrangpur").ifPresent(ch -> {
            if (ch.getPhotoCount() != 14) {
                ch.setPhotoCount(14);
                ch.setActivities(Arrays.asList(
                    "Mass congregational Harinam Samavesh on the banks of river Indravati",
                    "District Level Sankirtan and Loka Kala Samabesa uniting 328+ village mandalis",
                    "Gramin Sanskar Kendra imparting Gita shlokas and character education",
                    "Preservation of traditional tribal Desia, Dhemsa folk arts & musical instruments",
                    "Monthly village Parikrama and community prasad distribution"
                ));
                chapterRepository.save(ch);
            }
        });
        if (chapterRepository.count() == 0) {
            seedChapters();
        } else {
            if (!chapterRepository.existsByCityKey("jharsuguda")) {
                chapterRepository.save(new CityChapter("jharsuguda", "Jharsuguda", 
                    "ଝାରସୁଗୁଡ଼ା • Brajrajnagar & Paschima Odisha Industrial-Tribal Sankirtan Peetha",
                    "Jharsuguda District Seva Sangha & Mridanga Mandali Acharyas", "+91 94378 XXXXX", "Paschima Odisha Kirtan", 4,
                    Arrays.asList(
                        "Grand Nagar Sankirtan & Prabhat Pheri across Jharsuguda, Brajrajnagar & Belpahar",
                        "Preservation of traditional Sambalpuri-Jagannath folk kirtan & Dhol-Nishan seva",
                        "Gramin Annadan seva shivir & warm clothes distribution for industrial and rural laborers",
                        "Youth Mridanga (Khol) training camps and Ramachandi-Jagannath satsang sabhas"
                    )));
            } else {
                chapterRepository.findByCityKey("jharsuguda").ifPresent(ch -> {
                    ch.setPhotoCount(4);
                    chapterRepository.save(ch);
                });
            }
            if (!chapterRepository.existsByCityKey("kalahandi")) {
                chapterRepository.save(new CityChapter("kalahandi", "Kalahandi", 
                    "କଳାହାଣ୍ଡି • Manikeswari Peetha & Tel Valley Sankirtan Kendra",
                    "Kalahandi District Sankirtan Seva Samiti & Maa Manikeswari Mandali", "+91 94379 XXXXX", "Manikeswari Peetha", 2,
                    Arrays.asList(
                        "Maa Manikeswari Chhatar Yatra Mahotsav mass Harinam Sankirtan procession",
                        "Ancient Tel river valley Jagannath temple parikrama and Prabhat Pheri yatras",
                        "Gramin Annadan seva shivir & famine relief grain bank for tribal settlements in Thuamul Rampur",
                        "Free Ghanta, Kartal & Mridanga instrument distribution to 20+ village kirtan mandalis"
                    )));
            }
        }
        if (photoRepository.count() == 0) {
            seedPhotos();
        } else {
            if (photoRepository.findByCityKey("malkangiri").stream().noneMatch(p -> p.getPhotoKey() != null && p.getPhotoKey().contains("video"))) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-malkangiri-video-1", "ମାଲକାନଗିରି ଗ୍ରାମୀଣ ପାଦପ୍ରକ୍ଷାଳନ ସ୍ୱାଗତ, ତୁଳସୀ ଚଉରା ପ୍ରଣାମ ଓ ମନ୍ଦିର ପରିକ୍ରମା (Live Video)", "Malkangiri", "malkangiri",
                        "sankirtan", "🎥 Live HD Video (Gramin Seva Yatra)", "2025", "assets/images/malkangiri-gramin-temple-parikrama-poster.jpg",
                        "Authentic ground video (02m 33s) from rural Malkangiri: Traditional Padaprakshalan and floral welcome of Parishad State President Sri Sidhartha Sankar Swain by village women devotees, Shankhadhwani Harinam Sankirtan procession, Tulasi Chaura Sashtanga Pranam, and temple parikrama.",
                        "Gramin Temple Peetha, Malkangiri",
                        Arrays.asList("Malkangiri", "Gramin Yatra", "Live Video", "Padaprakshalan", "Temple Parikrama")),
                    new ActivityPhoto("photo-malkangiri-video-2", "ମାଲକାନଗିରି ମହାସଂକୀର୍ତ୍ତନ ଓ ଲୋକକଳା ସମାବେଶ ଶୋଭାଯାତ୍ରା (Live Video)", "Malkangiri", "malkangiri",
                        "sankirtan", "🎥 Live HD Video (District Samabesa)", "2024", "assets/images/malkangiri-sankirtan-samabesa-procession.jpg",
                        "Authentic ground video from the Malkangiri District Samabesa featuring President Sri Sidhartha Sankar Swain, sevaks, and local devotees in grand Harinam Sankirtan procession with traditional mridanga and dhol.",
                        "Malkangiri Town, Malkangiri",
                        Arrays.asList("Malkangiri", "Maha Samabesa", "Live Video", "Nagar Sankirtan"))
                ));
            }
            if (photoRepository.findByCityKey("malkangiri").stream().noneMatch(p -> "photo-malkangiri-7".equals(p.getPhotoKey()))) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-malkangiri-7",
                        "ମାଲକାନଗିରି ଜିଲ୍ଲା ନେତୃତ୍ୱ — ସଭାପତି ଓ ସମ୍ପାଦକ (District Leadership)",
                        "Malkangiri", "malkangiri", "satsang", "District Leadership", "2025",
                        "assets/images/malkangiri-district-leadership-president-secretary.jpg",
                        "Malkangiri District unit leadership record featuring District President Sri Ramachandra Gouda and District Secretary Sri Rama Chandra Majhi beside the sacred Tulasi Chaura.",
                        "Malkangiri District Headquarters",
                        Arrays.asList("Malkangiri", "Leadership", "President", "Secretary", "Tulasi Chaura")),
                    new ActivityPhoto("photo-malkangiri-8",
                        "ଚିତ୍ରକୋଣ୍ଡା ବ୍ଲକ୍ — ସଂକୀର୍ତ୍ତନ ମଣ୍ଡଳୀ ଓ ଲୋକକଳା ଦଳ (Chitrakonda Block)",
                        "Malkangiri", "malkangiri", "lok-kala", "Block Sankirtan & Lok Kala", "2025",
                        "assets/images/malkangiri-block-chitrakonda-mandali-folk-arts.jpg",
                        "Official Chitrakonda Block Parishad sheet documenting village kirtan mandalis, temple gatherings, and traditional tribal folk dance troupes across Chitrakonda.",
                        "Chitrakonda Block, Malkangiri",
                        Arrays.asList("Malkangiri", "Chitrakonda", "Sankirtan Mandali", "Lok Kala", "Tribal Folk Dance")),
                    new ActivityPhoto("photo-malkangiri-9",
                        "ଖଇରପୁଟ ବ୍ଲକ୍ — ମା’ ମଉଳି ମଣ୍ଡଳୀ ଓ ବଣ୍ଡା ପରମ୍ପରା (Khairput Block)",
                        "Malkangiri", "malkangiri", "lok-kala", "Block Sankirtan & Bonda Heritage", "2025",
                        "assets/images/malkangiri-block-khairput-mandali-bonda-heritage.jpg",
                        "Khairput Block documentation sheet featuring Maa Mauli Sankirtan Mandali Kata Meta (02-05-2025), community kirtan assemblies, and traditional Bonda folk dance.",
                        "Khairput & Kata Meta, Malkangiri",
                        Arrays.asList("Malkangiri", "Khairput", "Kata Meta", "Bonda Heritage", "Maa Mauli Mandali")),
                    new ActivityPhoto("photo-malkangiri-10",
                        "କାଲିମେଳା ବ୍ଲକ୍ — ହରିନାମ ସଂକୀର୍ତ୍ତନ ଓ ବଣ୍ଡା ନୃତ୍ୟ (Kalimela Block)",
                        "Malkangiri", "malkangiri", "lok-kala", "Block Sankirtan & Bonda Dance", "2025",
                        "assets/images/malkangiri-block-kalimela-sankirtan-bonda-dance.jpg",
                        "Kalimela Block Parishad sheet displaying Harinam Sankirtan congregations, saree-clad mridanga troupes, traditional Bonda Dance, and indigenous cultural costumes.",
                        "Kalimela Block, Malkangiri",
                        Arrays.asList("Malkangiri", "Kalimela", "Bonda Dance", "Mridanga", "Harinam Sankirtan")),
                    new ActivityPhoto("photo-malkangiri-11",
                        "ମାଲକାନଗିରି ବ୍ଲକ୍ — ମଣ୍ଡଳୀ ସମାବେଶ ଓ ବାଦ୍ୟକର ଦଳ (Malkanagiri Block)",
                        "Malkangiri", "malkangiri", "sankirtan", "Block Mandali & Percussion", "2025",
                        "assets/images/malkangiri-block-malkanagiri-mandali-drummers.jpg",
                        "Malkanagiri Block compilation showcasing stage assemblies, temple groups, white-plumed traditional drummers and dancers, and women kirtan mandalis.",
                        "Malkanagiri Block, Malkangiri",
                        Arrays.asList("Malkangiri", "Malkanagiri Block", "Women Mandali", "Traditional Drummers")),
                    new ActivityPhoto("photo-malkangiri-12",
                        "କୋରୁକୋଣ୍ଡା ବ୍ଲକ୍ — ପ୍ରମାଣପତ୍ର ବଣ୍ଟନ ଓ ଲୋକନୃତ୍ୟ (Korukonda Block)",
                        "Malkangiri", "malkangiri", "satsang", "Mandali Felicitations & Folk Arts", "2025",
                        "assets/images/malkangiri-block-korukonda-certificates-folk-arts.jpg",
                        "Korukonda Block documentation collage highlighting Parishad certificate lineups, temple kirtan groups, and traditional Bonda and indigenous folk troupes.",
                        "Korukonda Block, Malkangiri",
                        Arrays.asList("Malkangiri", "Korukonda", "Certificates", "Bonda Folk Arts")),
                    new ActivityPhoto("photo-malkangiri-13",
                        "ପଡ଼ିଆ ବ୍ଲକ୍ — ମଣ୍ଡଳୀ ପ୍ରମାଣପତ୍ର ଓ ଆଦିବାସୀ ସଂସ୍କୃତି (Podia Block)",
                        "Malkangiri", "malkangiri", "satsang", "Mandali Certificates & Heritage", "2025",
                        "assets/images/malkangiri-block-podia-certificates-mandali.jpg",
                        "Podia Block Parishad compilation showcasing official mandali certificate distribution lineups, pandal leaders, and local tribal cultural heritage.",
                        "Podia Block, Malkangiri",
                        Arrays.asList("Malkangiri", "Podia", "Certificates", "Mandali Seva", "Tribal Heritage")),
                    new ActivityPhoto("photo-malkangiri-14",
                        "ମାଥିଲି ବ୍ଲକ୍ — ମହିଳା ସଂକୀର୍ତ୍ତନ ଓ ସିମଲ ଟୁଡୁ ଲୋକଦଳ (Mathili Block)",
                        "Malkangiri", "malkangiri", "lok-kala", "Women Mandali & Folk Troupe", "2025",
                        "assets/images/malkangiri-block-mathili-women-mandali-folk-troupe.jpg",
                        "Mathili Block collage highlighting women sankirtan mandalis in pink and yellow sarees alongside the Simal Tudu traditional dhol and tribal folk dance troupe.",
                        "Mathili Block, Malkangiri",
                        Arrays.asList("Malkangiri", "Mathili", "Women Mandali", "Simal Tudu", "Dhol Folk Dance"))
                ));
            }
                        if (photoRepository.findByCityKey("puri").stream().noneMatch(p -> p.getPhotoKey() != null && p.getPhotoKey().contains("video"))) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-puri-video-1", "‘ଆର୍ଗସ ନ୍ୟୁଜ’ ପ୍ରସାରଣ — ଶ୍ରୀକ୍ଷେତ୍ର ସିଂହଦ୍ୱାର ପ୍ରତିଦିନ ସଂକୀର୍ତ୍ତନ (Live Video)", "Puri Dham", "puri",
                        "sankirtan", "🎥 Live Broadcast Video (Argus News)", "2024", "assets/images/puri-singhadwara-daily-sankirtan-mandali.jpg",
                        "Official television broadcast on Argus News: Rural and state sankirtan mandalis performing daily devotional kirtan with mridanga and kartal before holy Singhadwara and Aruna Stambha of Sri Jagannath Mandir.",
                        "Singhadwara & Aruna Stambha, Sri Jagannath Temple, Puri",
                        Arrays.asList("Puri", "Argus News", "Live Video", "Singhadwara", "Harinam Sankirtan")),
                    new ActivityPhoto("photo-puri-video-2", "‘ଆର୍ଗସ ନ୍ୟୁଜ’ ପ୍ରସାରଣ — ପୁରୀ ବଡ଼ଦାଣ୍ଡ ମହିଳା ଓ ଗ୍ରାମୀଣ ସଂକୀର୍ତ୍ତନ ଶୋଭାଯାତ୍ରା (Live Video)", "Puri Dham", "puri",
                        "sankirtan", "🎥 Live Broadcast Video (Argus News)", "2024", "assets/images/puri-badadanda-women-sankirtan-shobhayatra.jpg",
                        "Spectacular live coverage on Argus News: Hundreds of women sankirtaniyas in traditional attire performing Harinam along Puri Badadanda, with mridanga acharyas and on-field leadership interview on traditional artists patronage.",
                        "Grand Road (Badadanda), Puri",
                        Arrays.asList("Puri", "Argus News", "Live Video", "Women Mandali", "Shobhayatra", "Badadanda"))
                ));
            }
            if (photoRepository.findByCityKey("puri").stream().noneMatch(p -> "photo-puri-5".equals(p.getPhotoKey()))) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-puri-5", "ପୁରୀ ସାଂସଦ ଡଃ ସମ୍ବିତ ପାତ୍ରଙ୍କ ସହ ସୌଜନ୍ୟମୂଳକ ସାକ୍ଷାତ ଓ ସମ୍ବର୍ଦ୍ଧନା", "Puri Dham", "puri",
                        "satsang", "Official Dignitary Meet", "2025", "assets/images/puri-mp-sambit-patra-felicitation.jpg",
                        "Parishad State President Sri Sidhartha Sankar Swain, senior saints, and delegation honoring Hon'ble Puri MP Dr. Sambit Patra with sacred Jagannath Dham literature and traditional uttariya.",
                        "Conference Hall, Puri",
                        Arrays.asList("Puri", "Sambit Patra", "MP Puri", "Official Meet", "Felicitation")),
                    new ActivityPhoto("photo-puri-6", "ପୁରୀରେ ପ୍ରଶାସନିକ ଅଧିକାରୀ ଓ ସାଧୁସନ୍ଥଙ୍କ ସହ ସଂକୀର୍ତ୍ତନ ଆଲୋଚନା", "Puri Dham", "puri",
                        "satsang", "Official Meeting", "2025", "assets/images/puri-administrative-dignitary-delegation.jpg",
                        "State President Sri Sidhartha Sankar Swain along with senior saint and Parishad representative honoring an administrative dignitary with traditional Sambalpuri uttariya in Puri.",
                        "Puri Dham",
                        Arrays.asList("Puri", "Administration", "Official Meeting", "Leadership")),
                    new ActivityPhoto("photo-puri-7", "ପୁରୀ ଜିଲ୍ଲାପାଳ ଶ୍ରୀ ଦିବ୍ୟଜ୍ୟୋତି ପରିଡ଼ା, IASଙ୍କୁ ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ମହାସଂକୀର୍ତ୍ତନ ନିମନ୍ତ୍ରଣ ପତ୍ର ଓ ଉତ୍ତରୀୟ ଅର୍ପଣ", "Puri Dham", "puri",
                        "satsang", "Official Collector Meet", "2025", "assets/images/puri-dignitary-invitation-uttariya.jpg",
                        "Parishad State President Sri Sidhartha Sankar Swain, senior saint, and organizers presenting an official Odia invitation letter and traditional uttariya to Puri District Collector & Magistrate Sri Dibyajyoti Parida, IAS for Srikhetra Puri Sankirtan.",
                        "Collectorate Office, Puri Dham",
                        Arrays.asList("Puri", "Dibyajyoti Parida", "Collector Puri", "IAS", "Invitation", "Uttariya")),
                    new ActivityPhoto("photo-puri-video-3", "ଶ୍ରୀମନ୍ଦିର ସିଂହଦ୍ୱାର ସମ୍ମୁଖରେ ନାମ ସଂକୀର୍ତ୍ତନ ଶୁଭାରମ୍ଭ — ଭକ୍ତ ସମାବେଶ (Live Video)", "Puri Dham", "puri",
                        "sankirtan", "🎥 Live HD Video (Srimandir Singhadwara)", "2025", "assets/images/puri-srimandir-singhadwara-sankirtan-flag-poster.jpg",
                        "Devotional live footage (01m 26s) right before Sri Jagannath Mandir Singhadwara & Aruna Stambha in Puri: Hundreds of women kirtaniyas and village mandalis led by State President Sri Sidhartha Sankar Swain singing Harinam Sankirtan.",
                        "Singhadwara & Aruna Stambha, Srimandir, Puri",
                        Arrays.asList("Puri", "Srimandir", "Singhadwara", "Live Video", "Shubarambha", "Harinam Sankirtan")),
                    new ActivityPhoto("photo-puri-video-4", "ପୁରୀ ଶ୍ରୀଜଗନ୍ନାଥ ମନ୍ଦିର ଅନିର୍ଦ୍ଦିଷ୍ଟ କାଳୀନ ସଂକୀର୍ତ୍ତନ ଶୁଭାରମ୍ଭ (Live Video)", "Puri Dham", "puri",
                        "sankirtan", "🎥 Live HD Video (Srimandir Launch)", "2025", "assets/images/puri-srimandir-sankirtan-banner-poster.jpg",
                        "Live ground darshan (37s) showing devotees holding the official Parishad banner for the continuous Harinam Sankirtan mission at Srikhetra Puri Sri Jagannath Mandir.",
                        "Badadanda & Srimandir East Gate, Puri",
                        Arrays.asList("Puri", "Srimandir", "Banner Launch", "Live Video", "Badadanda"))
                ));
            }
            photoRepository.findByCityKey("puri").stream()
                .filter(p -> "photo-puri-7".equals(p.getPhotoKey()))
                .findFirst()
                .ifPresent(p -> {
                    p.setTitle("ପୁରୀ ଜିଲ୍ଲାପାଳ ଶ୍ରୀ ଦିବ୍ୟଜ୍ୟୋତି ପରିଡ଼ା, IASଙ୍କୁ ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ମହାସଂକୀର୍ତ୍ତନ ନିମନ୍ତ୍ରଣ ପତ୍ର ଓ ଉତ୍ତରୀୟ ଅର୍ପଣ");
                    p.setCategoryLabel("Official Collector Meet");
                    p.setDescription("Parishad State President Sri Sidhartha Sankar Swain, senior saint, and organizers presenting an official Odia invitation letter and traditional uttariya to Puri District Collector & Magistrate Sri Dibyajyoti Parida, IAS for Srikhetra Puri Sankirtan.");
                    p.setLocation("Collectorate Office, Puri Dham");
                    p.setTags(Arrays.asList("Puri", "Dibyajyoti Parida", "Collector Puri", "IAS", "Invitation", "Uttariya"));
                    photoRepository.save(p);
                });
            if (photoRepository.findByCityKey("puri").stream().noneMatch(p -> "photo-puri-video-5".equals(p.getPhotoKey()))) {
                photoRepository.save(
                    new ActivityPhoto("photo-puri-video-5",
                        "ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ସନ୍ଧ୍ୟା ମହାସଂକୀର୍ତ୍ତନ, ବିଶାଳ ଶ୍ରୀରାମ ବିଗ୍ରହ ଦର୍ଶନ ଓ ମଣ୍ଡପ ପୂଜା (Live Video)",
                        "Puri Dham", "puri", "sankirtan", "🎥 Live HD Video (Mandap & Darshan)", "2025",
                        "assets/images/puri-sankirtan-ram-mandir-mandap-poster.jpg",
                        "Evening devotional gathering (01m 31s) in Puri showcasing thousands of devotees before a grand Sri Rama Vigraha, garlanded mandap pillared hall, elders leading Harinam Sankirtan chants, homa-kunda, deepa, and temple puja rituals.",
                        "Mandap Peetha, Puri Dham",
                        Arrays.asList("Puri", "Sri Rama Darshan", "Mandap Sankirtan", "Live Video", "Sandhya Puja"))
                );
            }
            if (photoRepository.findByCityKey("puri").stream().noneMatch(p -> "photo-puri-8".equals(p.getPhotoKey()))) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-puri-8",
                        "ନୀଳାଚଳ ଆଶ୍ରମରେ ସାଧୁସନ୍ଥ ଓ ଭକ୍ତବୃନ୍ଦଙ୍କ ମହାପ୍ରସାଦ ଅନ୍ନଦାନ ସେବା (ପଂକ୍ତି ଭୋଜନ)",
                        "Puri Dham", "puri", "annadan", "Annadan & Prasad Seva", "2026",
                        "assets/images/puri-nilachala-mahaprasad-annadan-seva-1.jpg",
                        "Sadhus, saints, youth sevaks, and devotees seated in orderly pangat rows inside the decorated ashram courtyard receiving warm sacred Mahaprasad & Annadan Seva in Puri.",
                        "Nilachala Ashram, Puri Dham",
                        Arrays.asList("Puri", "Annadan", "Mahaprasad", "Sadhu Seva", "Pangat")),
                    new ActivityPhoto("photo-puri-9",
                        "ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ସନ୍ଥସମାବେଶ ଓ ସାମୂହିକ ପ୍ରସାଦ ସେବନ ପଂକ୍ତି",
                        "Puri Dham", "puri", "annadan", "Annadan & Prasad Seva", "2026",
                        "assets/images/puri-nilachala-mahaprasad-annadan-seva-2.jpg",
                        "Senior saffron-clad saints, Vaishnava devotees, and local youths dining together with reverence on brass thalis in congregational Mahaprasad seva at Puri.",
                        "Nilachala Ashram, Puri Dham",
                        Arrays.asList("Puri", "Annadan", "Saints", "Community Seva")),
                    new ActivityPhoto("photo-puri-10",
                        "ପବିତ୍ର ମଠ ପ୍ରାଙ୍ଗଣରେ କଦଳୀ ପତ୍ରରେ ସାଧୁସନ୍ଥ ମହାପ୍ରସାଦ ସେବା",
                        "Puri Dham", "puri", "annadan", "Matha Prasad Seva", "2026",
                        "assets/images/puri-matha-sadhu-sammelan-prasad-seva.jpg",
                        "Venerable saints, Vaishnavas, and elders seated upon traditional banana leaves inside an ancient whitewashed Puri Matha courtyard beneath sacred Tulasi and coconut palms.",
                        "Ancient Matha Courtyard, Puri Dham",
                        Arrays.asList("Puri", "Matha Seva", "Sadhu Sammelan", "Banana Leaf Prasad")),
                    new ActivityPhoto("photo-puri-11",
                        "ଗଜପତି ଦିବ୍ୟସିଂହ ଦେବ ୩୪ ଅଙ୍କ ଶିଳାସ୍ତମ୍ଭ ସ୍ଥାପନା ଓ ପବିତ୍ର ପୂଜା ସେବା",
                        "Puri Dham", "puri", "satsang", "Heritage Plaque & Consecration", "2026",
                        "assets/images/puri-gajapati-divyasingha-deba-shila-stambha-seva.jpg",
                        "Parishad State President Sri Sidhartha Sankar Swain and devotees holding an engraved Odia marble plaque (\"ଗଜପତି ଦିବ୍ୟସିଂହ ଦେବ • ୩୪ ଅଙ୍କ ଶେଷ ୩୧ ଦିନ • ୦୪.୧୧.୨୬\") alongside a senior sadhu consecrating a stone pedestal in Puri.",
                        "Heritage Peetha, Puri Dham",
                        Arrays.asList("Puri", "Gajapati Dibyasingha Deba", "Heritage Plaque", "Consecration")),
                    new ActivityPhoto("photo-puri-video-6",
                        "‘ଆର୍ଗସ ନ୍ୟୁଜ’ — ଏଣିକି ପୁରୀରେ ଦୈନିକ ହେବ ନାମ ସଂକୀର୍ତ୍ତନ (ବଡ଼ସନ୍ଥ ମଠ ସାମ୍ବାଦିକ ସମ୍ମିଳନୀ - Live Video)",
                        "Puri Dham", "puri", "sankirtan", "🎥 Live Broadcast Video (Argus News)", "2026",
                        "assets/images/puri-argus-news-daily-sankirtan-badasantha-matha-poster.jpg",
                        "Official Argus News television broadcast (01m 31s) from Badasantha Matha, Puri featuring Matha Mahanta Sri Dibyananda Maharaj and Parishad Working President Sri Sidhartha Sankar Swain announcing daily Harinam Sankirtan across 314 blocks of Odisha.",
                        "Badasantha Matha, Puri Dham",
                        Arrays.asList("Puri", "Argus News", "Badasantha Matha", "Live Video", "Daily Sankirtan")),
                    new ActivityPhoto("photo-puri-video-7",
                        "ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ନଗର ସଂକୀର୍ତ୍ତନ ଓ ପବିତ୍ର ଧ୍ୱଜା ଶୋଭାଯାତ୍ରା (Live Video)",
                        "Puri Dham", "puri", "sankirtan", "🎥 Live HD Video (Nagar Shobhayatra)", "2026",
                        "assets/images/puri-sankirtan-nagar-shobhayatra-street-poster.jpg",
                        "Authentic ground clip showing synchronized rows of kirtan youth artistes in yellow dhotis and red kurtas marching with saffron-red flags and the official Parishad banner.",
                        "Main Avenue, Puri",
                        Arrays.asList("Puri", "Nagar Sankirtan", "Shobhayatra", "Live Video", "Youth Mandali")),
                    new ActivityPhoto("photo-puri-video-8",
                        "ଶ୍ରୀକ୍ଷେତ୍ର ମହୋଦଧି ଗୋବିନ୍ଦ ଦ୍ୱାଦଶୀ ପବିତ୍ର ସ୍ନାନ ଓ ୧୦୮ କୁମ୍ଭ ପଞ୍ଚାମୃତ ଅର୍ପଣ — OTV (Live Video)",
                        "Puri Dham", "puri", "satsang", "🎥 Live Broadcast Video (OTV News)", "2026",
                        "assets/images/puri-mahodadhi-gobinda-dwadashi-panchamruta-snana-otv-poster.jpg",
                        "Full 04m 28s OdishaTV (OTV) ground broadcast from Puri Mahodadhi Sea Beach on Gobinda Dwadashi featuring Barachhata Matha Mahavir Vigraha, Mahaprabhu Agyanmala, 108 Kumbha Panchamruta procession, senior saints, and State President Sri Sidhartha Sankar Swain.",
                        "Mahodadhi Sea Beach, Puri Dham",
                        Arrays.asList("Puri", "OTV News", "Mahodadhi Snana", "Gobinda Dwadashi", "Live Video", "Sadhu Sammelan"))
                ));
            }
            if (photoRepository.findByCityKey("puri").stream().noneMatch(p -> "photo-puri-12".equals(p.getPhotoKey()))) {
                photoRepository.save(
                    new ActivityPhoto("photo-puri-12",
                        "ପୁରୀ ଆରକ୍ଷୀ ଅଧୀକ୍ଷକ (SP) ଓ ଓଡ଼ିଶା ପୋଲିସ୍‌ ଅଧିକାରୀଙ୍କ ସହ ସୌଜନ୍ୟମୂଳକ ସାକ୍ଷାତ",
                        "Puri Dham", "puri", "satsang", "Official Police Meet", "2026",
                        "assets/images/puri-sp-office-police-superintendent-meeting.jpg",
                        "Parishad State President Sri Sidhartha Sankar Swain and senior Vaishnava saint presenting ceremonial Sambalpuri uttariya and Parishad literature to the senior Odisha Police IPS Officer at the Superintendent of Police Office in Puri for peaceful Sankirtan procession coordination.",
                        "Superintendent of Police (SP) Office, Puri",
                        Arrays.asList("Puri", "Odisha Police", "SP Office", "IPS", "Official Meeting", "Uttariya"))
                );
            }
                        if (photoRepository.findByCityKey("koraput").stream().noneMatch(p -> p.getPhotoKey() != null && p.getPhotoKey().contains("video"))) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-koraput-video-1", "ଜୟପୁର ଦଶହରା ପଡ଼ିଆ ଜିଲ୍ଲା ସ୍ତରୀୟ ସଂକୀର୍ତ୍ତନ ମହାସମାବେଶ — ବିଧାୟକ ତାରା ପ୍ରସାଦ ବାହିନୀପତି (Live Video)", "Koraput", "koraput",
                        "sankirtan", "🎥 Live HD Video (UD Media News)", "2024", "assets/images/koraput-sambad-mahasamabesa-darshan.jpg",
                        "Full 9m37s live coverage by UD Media News from Dussehra Padia, Jeypore (22 April 2024): Reception of Chief Guest Jeypore MLA Shri Tara Prasad Bahinipati, ceremonial Pradeep Prajwalan & Jagannath Puja with State President Sri Sidhartha Sankar Swain, and ecstatic Radhe Radhe Harinam Sankirtan with thousands of devotees.",
                        "Dussehra Padia, Jeypore, Koraput",
                        Arrays.asList("Koraput", "Jeypore", "UD Media News", "Live Video", "Tara Prasad Bahinipati", "Mahasamabesa")),
                    new ActivityPhoto("photo-koraput-video-2", "‘ଆର୍ଗସ ନ୍ୟୁଜ’ରେ ଆଦିବାସୀ ଚଢେଇଆ-ଚଢେଇଆଣୀ ଲୋକନୃତ୍ୟ ସଚେତନତା (Live Video)", "Koraput", "koraput",
                        "lok-kala", "🎥 Live HD Video (Argus News)", "2024", "assets/images/koraput-chadeia-dance-broadcast-thumb.jpg",
                        "Official television broadcast on Argus News: Traditional Chadeia-Chadeiani tribal folk dance awareness performance showcasing indigenous artistes, folk music, and cultural revival under the patronage of Sri Sri Jagannath Nam Sankirtan Loka Kala Parishad Odisha.",
                        "District Cultural Awareness Venue, Koraput",
                        Arrays.asList("Koraput", "Argus News", "Live Video", "Chadeia Dance", "Lok Kala"))
                ));
            }
                        if (photoRepository.findByCityKey("koraput").stream().noneMatch(p -> "photo-koraput-video-3".equals(p.getPhotoKey()))) {
                photoRepository.save(
                    new ActivityPhoto("photo-koraput-video-3", "କୋରାପୁଟ ବିଶାଳ ସମାବେଶ ଓ ଗଣମାଧ୍ୟମ ବକ୍ତବ୍ୟ — ଅଧ୍ୟକ୍ଷ ଶ୍ରୀ ସିଦ୍ଧାର୍ଥ ଶଙ୍କର ସ୍ୱାଇଁ (Live Video)", "Koraput", "koraput",
                        "satsang", "🎥 Live HD Video (Media Address)", "2025", "assets/images/koraput-press-address-seva-samavesh-poster.jpg",
                        "Full 04m 25s live media address from the massive Koraput congregation with State President Sri Sidhartha Sankar Swain speaking to OTV, Kalinga TV, Argus News, Kanak News & MK News before thousands of women devotees in pink sarees, outlining welfare & education seva across all 14 blocks of Koraput.",
                        "Koraput District Congregation Ground",
                        Arrays.asList("Koraput", "Press Address", "Live Video", "Seva Trust", "14 Blocks", "Media Coverage"))
                );
            }
                        if (photoRepository.findByCityKey("khordha").size() < 4) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-khordha-3", "୮ମ ରାଜ୍ୟସ୍ତରୀୟ ପୁସ୍ତକ ମହୋତ୍ସବ ଉଦଘାଟନ — ପାରମ୍ପରିକ ଲୋକକଳା ଦଳ", "Khordha", "khordha",
                        "lok-kala", "Lok Kala & Cultural Teams", "2026", "assets/images/khordha-book-fair-inauguration-folk-troupe.jpg",
                        "Performing at the Inauguration of 8th State level Book Fair at exhibition ground with various cultural Teams on 4/12/2026.",
                        "Exhibition Ground, Bhubaneswar (Khordha)",
                        Arrays.asList("Khordha", "Bhubaneswar", "Book Fair", "Exhibition Ground", "Lok Kala", "Inauguration", "2026")),
                    new ActivityPhoto("photo-khordha-4", "୮ମ ରାଜ୍ୟସ୍ତରୀୟ ପୁସ୍ତକ ମହୋତ୍ସବ — ସାଂସ୍କୃତିକ ଦଳ ସହ ପରିବେଷଣ", "Khordha", "khordha",
                        "lok-kala", "Lok Kala & Cultural Teams", "2026", "assets/images/khordha-book-fair-cultural-team-evening.jpg",
                        "Performing at the Inauguration of 8th State level Book Fair at exhibition ground with various cultural Teams on 4/12/2026.",
                        "Exhibition Ground, Bhubaneswar (Khordha)",
                        Arrays.asList("Khordha", "Bhubaneswar", "Book Fair", "Exhibition Ground", "Cultural Teams", "Lok Kala", "2026"))
                ));
            }
                        if (photoRepository.findByCityKey("jharsuguda").size() < 4) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-jharsuguda-1", "ଝାରସୁଗୁଡ଼ା ମହିଳା ସଂକୀର୍ତ୍ତନ ସେବା ମଣ୍ଡଳୀର ମହାସମାବେଶ", "Jharsuguda", "jharsuguda",
                        "sankirtan", "Women Sankirtan Mandali", "2024", "assets/images/jharsuguda-women-sankirtan-samavesh.jpg",
                        "Parishad State President Sri Sidhartha Sankar Swain with the vibrant Jharsuguda women sankirtan seva mandali in traditional Sambalpuri handloom sarees, dedicated to preserving Western Odisha Harinam folk traditions.",
                        "Jharsuguda District Headquarters, Jharsuguda",
                        Arrays.asList("Jharsuguda", "Women Mandali", "Sambalpuri Handloom", "Sankirtan Seva")),
                    new ActivityPhoto("photo-jharsuguda-2", "ଝାରସୁଗୁଡ଼ା ମହିଳା ମଣ୍ଡଳୀ ଆଲୋଚନା ଓ ବେତ ଫୁଲତୋଡ଼ା ସମ୍ବର୍ଦ୍ଧନା", "Jharsuguda", "jharsuguda",
                        "satsang", "Meeting & Felicitation", "2024", "assets/images/jharsuguda-women-mandali-felicitation.jpg",
                        "Parishad State President Sri Sidhartha Sankar Swain being welcomed and felicitated with handcrafted traditional cane bouquets by Jharsuguda women sankirtan seva mandali members and cultural organizers.",
                        "Jharsuguda Seva Bhavan, Jharsuguda",
                        Arrays.asList("Jharsuguda", "Felicitation", "Women Mandali", "Traditional Cane Bouquet")),
                    new ActivityPhoto("photo-jharsuguda-3", "Jharsuguda & Brajrajnagar Nagar Sankirtan", "Jharsuguda", "jharsuguda",
                        "sankirtan", "Harinam Sankirtan", "2025", "assets/images/jharsuguda-kirtan-mandali.svg",
                        "Harinam Sankirtan procession through Jharsuguda and Brajrajnagar town peethas with dhol and mridanga.",
                        "Jharsuguda & Brajrajnagar Towns, Jharsuguda",
                        Arrays.asList("Jharsuguda", "Brajrajnagar", "Nagar Sankirtan")),
                    new ActivityPhoto("photo-jharsuguda-4", "Paschima Odisha Tribal & Gramin Seva", "Jharsuguda", "jharsuguda",
                        "annadan", "Annadan Seva", "2025", "assets/images/jharsuguda-gramin-seva.svg",
                        "Community Annadan and warm clothes distribution for industrial and rural laborers in Kolabira and Laikera.",
                        "Kolabira & Laikera Blocks, Jharsuguda",
                        Arrays.asList("Jharsuguda", "Gramin Seva", "Annadan"))
                ));
            }
            if (photoRepository.findByCityKey("kalahandi").isEmpty()) {
                photoRepository.saveAll(Arrays.asList(
                    new ActivityPhoto("photo-kalahandi-1", "Maa Manikeswari Chhatar Yatra Sankirtan", "Kalahandi", "kalahandi",
                        "sankirtan", "Harinam Sankirtan", "2025", "assets/images/kalahandi-chhatar-yatra.svg",
                        "Ecstatic Harinam Sankirtan procession accompanying Maa Manikeswari during the historic Bhawanipatna Chhatar Yatra.",
                        "Bhawanipatna & Manikeswari Temple, Kalahandi",
                        Arrays.asList("Kalahandi", "Chhatar Yatra", "Manikeswari", "Sankirtan")),
                    new ActivityPhoto("photo-kalahandi-2", "Thuamul Rampur Tribal & Gramin Seva", "Kalahandi", "kalahandi",
                        "annadan", "Annadan Seva", "2025", "assets/images/kalahandi-gramin-seva.svg",
                        "Community Annadan, dry rations and winter blanket distribution for indigenous families across Thuamul Rampur.",
                        "Thuamul Rampur & Lanjigarh, Kalahandi",
                        Arrays.asList("Kalahandi", "Thuamul Rampur", "Gramin Seva", "Annadan"))
                ));
            }
        }
        if (documentRepository.count() == 0) {
            seedDocuments();
        } else {
            if (documentRepository.searchDocuments("srisrijagannath@sbi").isEmpty()) {
                documentRepository.save(new AuthDocument(
                    "Official Bank Account & UPI Donation QR (State Bank of India)",
                    "donation",
                    "UPI ID: srisrijagannath@sbi",
                    "State Bank of India (SBI) • SRI SRIJAGANNATH NAMA SANKIRT",
                    "2026",
                    "Helping hand to poor tribal artists and hari bhaktas , all donations are used in distribution of musical instruments, clothings and mahaprasad annadan, Youth seva, etc.",
                    "sbi-upi-donation-qr.png",
                    "assets/docs/sbi-upi-donation-qr.png",
                    "IMAGE",
                    "742 KB"
                ));
            }
            if (documentRepository.searchDocuments("income-tax-pan-card").isEmpty() && documentRepository.searchDocuments("PAN").isEmpty()) {
                documentRepository.save(new AuthDocument(
                    "Income Tax Department - Permanent Account Number (PAN) Card",
                    "tax",
                    "PAN: ....... 4L",
                    "Income Tax Department, Govt. of India (भारत सरकार)",
                    "2024",
                    "Official Permanent Account Number (PAN) card issued by the Income Tax Department, Government of India, to Sri Sri Jagannath Nama Sankirtan Lok Kala Parisad Odisha (Date of Incorporation/Formation: 20/04/2024). Valid statutory tax identity card for all legal and banking operations.",
                    "income-tax-pan-card.jpg",
                    "assets/docs/income-tax-pan-card.jpg",
                    "IMAGE",
                    "398 KB"
                ));
            }
        }
        System.out.println("🕉️ Sri Sri Jagannath Nam Sankirtan Loka Kala parisad Odisha: 18 Chapters & Auth Docs Initialized!");
    }

    private void seedChapters() {
        List<CityChapter> chapters = Arrays.asList(
            // 1. Puri
            new CityChapter("puri", "Puri Dham", "ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ • Mula Peetha & Central Headquarters",
                "Shri Jagannath Seva Samiti & Senior Kirtan Acharyas", "+91 94370 XXXXX", "Mula Peetha", 15,
                Arrays.asList(
                    "Daily Badadanda Harinam Nagar Sankirtan & Prabhat Pheri",
                    "Grand Ratha Yatra & Snana Yatra Seva Shivir along chariot route",
                    "Continuous Ananda Bazar Mahaprasad distribution to sadhus & pilgrims",
                    "Kartik Niyam Seva Akhanda Kirtan & Traditional Bhajan Samaroh"
                )),

            // 2. Malkangiri
            new CityChapter("malkangiri", "Malkangiri", "ମାଲକାନଗିରି • Swabhiman Anchal Tribal & Gramin Seva",
                "Malkangiri District Seva Sangha & Gramin In-charge", "+91 94380 XXXXX", "Tribal & Gramin Seva", 14,
                Arrays.asList(
                    "Swabhiman Anchal Gramin Harinam Sankirtan Yatras in remote villages",
                    "Free community Annadan & disaster relief camps for tribal families",
                    "Distribution of warm blankets, clothes, and essential supplies",
                    "Fostering devotional harmony and preserving indigenous traditions"
                )),

            // 3. Koraput
            new CityChapter("koraput", "Koraput", "କୋରାପୁଟ • Sabara Srikhetra & Jeypore Devotional Chapter",
                "Sabara Srikhetra Jagannath Mandir Seva Dal & Koraput District Samabesa Sangha", "+91 94390 XXXXX", "Sabara Srikhetra", 8,
                Arrays.asList(
                    "District Level Sankirtan and Loka Kala Mahasamabesa at Jeypore Dussehra Padia",
                    "Grand Nagar Sankirtan Shobhayatra from Jeypore Jagannath Mandir with 14 blocks",
                    "Preservation of tribal folk arts, Chadeia-Chadeiani dance, and indigenous music",
                    "Felicitation of traditional kirtan acharyas and musical instrument distribution"
                )),

            // 4. Nabarangpur
            new CityChapter("nabrangpur", "Nabarangpur", "ନବରଙ୍ଗପୁର • Southern Odisha Cultural & Youth Kendra",
                "Indravati Teer Sankirtan Parishad & District Samabesa Seva Sangha", "+91 94375 XXXXX", "Sankirtan Kendra", 14,
                Arrays.asList(
                    "Mass congregational Harinam Samavesh on the banks of river Indravati",
                    "District Level Sankirtan and Loka Kala Samabesa uniting 328+ village mandalis",
                    "Gramin Sanskar Kendra imparting Gita shlokas and character education",
                    "Preservation of traditional tribal Desia, Dhemsa folk arts & musical instruments",
                    "Monthly village Parikrama and community prasad distribution"
                )),

            // 5. Dhenkanal
            new CityChapter("dhenkanal", "Dhenkanal", "ଢେଙ୍କାନାଳ • Kapilash & Mahima Peetha Devotional Wing",
                "Kapilash Kshetra Bhakti Parishad & Dhenkanal District Branch", "+91 94382 XXXXX", "Lok Kala & Heritage", 10,
                Arrays.asList(
                    "District Level Sankirtan Mahasamabesa in Zilla Parishad Hall with 20,000+ devotees",
                    "Administrative coordination with District Collector for dedicated Sankirtan Mandap & land",
                    "Grand Nagar Sankirtan Shobhayatra authorized by Sub-Collector & SDM Dhenkanal",
                    "Revival & preservation of traditional Odia Pala, Daskathia & rural folk arts",
                    "District & municipal working committee meetings at sacred Sri Sri Dadhi Vaman Temple"
                )),

            // 6. Sambalpur
            new CityChapter("sambalpur", "Sambalpur", "ସମ୍ବଲପୁର • Western Odisha Lok Kala & Mridanga Hub",
                "Maa Samaleswari Bhakti Sangha & Sambalpur District Seva Mandali", "+91 99380 XXXXX", "Western Odisha Hub", 4,
                Arrays.asList(
                    "Administrative coordination & patronization of traditional Sambalpuri folk artistes",
                    "Paschima Odisha Grand Kirtan Samavesh (50+ Village Mandalis)",
                    "Free training camps for youth in traditional Mridanga (Khol) & Jhanja",
                    "Gramin Seva Yatra, women kirtan mandali empowerment & evening sanskar camps"
                )),

            // 7. Khordha & Bhubaneswar
            new CityChapter("khordha", "Khordha (Bhubaneswar)", "ଖୋର୍ଦ୍ଧା • Barunei Peetha & Central Secretariat",
                "Shri Sidhartha Sankar Swain (President)", "+91 94376 03767", "Central & Youth Wing", 4,
                Arrays.asList(
                    "Cultural Sankirtan & Lok Kala performance at 8th Odisha State Book Fair, Exhibition Ground (04/12/2026)",
                    "Weekly Central Harinam Prabhat Pheri & Sankirtan rally across Bhubaneswar-Khordha",
                    "Statutory coordination with Police Commissionerate & Govt. of India MoSJ&E",
                    "Srimad Bhagavad Gita & Bhagavata discourses for college youth"
                )),

            // 8. Balasore
            new CityChapter("balasore", "Balasore", "ବାଲେଶ୍ୱର • Khirachora Gopinath & Coastal Heritage",
                "Baleswar Bhakti Sankirtan Parishad & District Seva Samiti", "+91 94371 XXXXX", "Coastal Heritage", 4,
                Arrays.asList(
                    "Administrative coordination & patronization of Balasore district folk artistes",
                    "Khirachora Gopinath Kshetra Grand Nagar Sankirtan & Remuna Parikrama",
                    "Coastal fishermen community Annadan & devotional welfare seva",
                    "Preservation of northern Odisha Vaishnava kirtan & traditional pala heritage"
                )),

            // 9. Mayurbhanj
            new CityChapter("mayurbhanj", "Mayurbhanj", "ମୟୂରଭଞ୍ଜ • Dwitiya Srikhetra Baripada Chapter",
                "Haribaldev Jew Seva Dal & Tribal Kirtan Mandal", "+91 94372 XXXXX", "Dwitiya Srikhetra", 2,
                Arrays.asList(
                    "Dwitiya Srikhetra Baripada Ratha Yatra Grand Sankirtan procession",
                    "Tribal devotional music and Santhal-Odia devotional cultural confluence",
                    "Gramin sanskar camps across Similipal peripheral villages",
                    "Assistance to indigenous folk music artistes and instrument makers"
                )),

            // 10. Jagatsinghpur
            new CityChapter("jagatsinghpur", "Jagatsinghpur", "ଜଗତସିଂହପୁର • Maa Sarala Peetha & Coastal Seva",
                "Sarala Kshetra Sankirtan Mandali", "+91 94373 XXXXX", "Sarala Peetha", 2,
                Arrays.asList(
                    "Maa Sarala Peetha Morning Prabhat Pheri and Harinam rallies",
                    "Mahanadi Delta coastal cyclone & flood relief Annadan seva",
                    "Traditional Odia Sarala Mahabharat devotional reading camps",
                    "Village temple restoration and community cleanliness seva"
                )),

            // 11. Cuttack
            new CityChapter("cuttack", "Cuttack", "କଟକ • Millennium City & Mahanadi Yajna Kendra",
                "Mahanadi Teer Harinam Mandal", "+91 97780 XXXXX", "Mahanadi Kendra", 2,
                Arrays.asList(
                    "24-Hour Akhanda Harinam Mahayajna on Mahanadi Gadagadia Ghat",
                    "State level Pala, Daskathia, and classical Odissi bhajan festival",
                    "Continuous Annadan and emergency community relief drives",
                    "Training workshops for authentic Odia Khol and Kartal rhythms"
                )),

            // 12. Sundargarh
            new CityChapter("sundargarh", "Sundargarh", "ସୁନ୍ଦରଗଡ଼ • Vedavyas & Northern Forest Tribal Wing",
                "Vedavyas Sangam Sankirtan Parishad", "+91 94374 XXXXX", "Tribal & Youth Wing", 2,
                Arrays.asList(
                    "Vedavyas Triveni Sangam Akhanda Harinam Sankirtan Yatra",
                    "Tribal village outreach and moral education shivirs across Sundargarh",
                    "Youth Bhagavad Gita study circles in college and mining belts",
                    "Distribution of clothes, books, and mridanga to rural mandalis"
                )),

            // 13. Nuapada
            new CityChapter("nuapada", "Nuapada", "ନୂଆପଡ଼ା • Yogeswar Peetha & Border Seva Chapter",
                "Yogeswar Temple Bhakti Mandali", "+91 94376 XXXXX", "Gramin Seva Hub", 2,
                Arrays.asList(
                    "Yogeswar Peetha border village Harinam Samavesh and Rath Yatra",
                    "Drought-prone area community grain bank and free cooked meals",
                    "Tribal folklore bhajan preservation and evening prayer centers",
                    "Youth moral upliftment and drug-free society awareness drives"
                )),

            // 14. Balangir
            new CityChapter("balangir", "Balangir", "ବଲାଙ୍ଗୀର • Harishankar & Gandhamardan Cultural Peetha",
                "Gandhamardan Harinam Samiti", "+91 94377 XXXXX", "Gandhamardan Hub", 2,
                Arrays.asList(
                    "Harishankar Kshetra Gandhamardan foothills Akhanda Kirtan Yajna",
                    "Western Odisha folk bhajan sammelan and traditional Dalkhai-bhakti arts",
                    "Traditional herbal health & Annadan camps for visiting pilgrims",
                    "Empowering rural youth with devotional instrument playing skills"
                )),

            // 15. Boudh
            new CityChapter("boudh", "Boudh", "ବୌଦ୍ଧ • Central Mahanadi Heritage & Sadhu Seva",
                "Boudh Jagannath Temple Parishad", "+91 94378 XXXXX", "Mahanadi Heritage", 2,
                Arrays.asList(
                    "Mahanadi river valley ancient temple parikrama and Harinam yatra",
                    "Sadhu, ascetic, and visiting pilgrim seva and Mahaprasad feasts",
                    "Preservation of century-old Odia palm-leaf devotional literature",
                    "Village tree plantation and sacred pond renovation seva"
                )),

            // 16. Bargarh
            new CityChapter("bargarh", "Bargarh", "ବରଗଡ଼ • Dhanu Yatra & Nrusinghanath Devotional Hub",
                "Dhanu Yatra Bhakti Samiti & Nrusinghanath Mandal", "+91 94379 XXXXX", "Dhanu Yatra Hub", 2,
                Arrays.asList(
                    "World famous Dhanu Yatra Mahotsav mass Harinam procession",
                    "Nrusinghanath Kshetra sacred stream parikrama and kirtan camp",
                    "Agricultural community devotional unity and sanskar gatherings",
                    "Free mridanga instrument distribution to 25+ farmer kirtan mandalis"
                )),

            // 17. Jharsuguda
            new CityChapter("jharsuguda", "Jharsuguda", "ଝାରସୁଗୁଡ଼ା • Brajrajnagar & Paschima Odisha Industrial-Tribal Sankirtan Peetha",
                "Jharsuguda District Seva Sangha & Mridanga Mandali Acharyas", "+91 94378 XXXXX", "Paschima Odisha Kirtan", 4,
                Arrays.asList(
                    "Grand Nagar Sankirtan & Prabhat Pheri across Jharsuguda, Brajrajnagar & Belpahar",
                    "Preservation of traditional Sambalpuri-Jagannath folk kirtan & Dhol-Nishan seva",
                    "Gramin Annadan seva shivir & warm clothes distribution for industrial and rural laborers",
                    "Youth Mridanga (Khol) training camps and Ramachandi-Jagannath satsang sabhas"
                )),

            // 18. Kalahandi
            new CityChapter("kalahandi", "Kalahandi", "କଳାହାଣ୍ଡି • Manikeswari Peetha & Tel Valley Sankirtan Kendra",
                "Kalahandi District Sankirtan Seva Samiti & Maa Manikeswari Mandali", "+91 94379 XXXXX", "Manikeswari Peetha", 2,
                Arrays.asList(
                    "Maa Manikeswari Chhatar Yatra Mahotsav mass Harinam Sankirtan procession",
                    "Ancient Tel river valley Jagannath temple parikrama and Prabhat Pheri yatras",
                    "Gramin Annadan seva shivir & famine relief grain bank for tribal settlements in Thuamul Rampur",
                    "Free Ghanta, Kartal & Mridanga instrument distribution to 20+ village kirtan mandalis"
                ))
        );

        chapterRepository.saveAll(chapters);
    }

    private void seedPhotos() {
        List<ActivityPhoto> photos = Arrays.asList(
            // 1. Puri
            new ActivityPhoto("photo-puri-0", "ଶ୍ରୀକ୍ଷେତ୍ର ବଡ଼ଦାଣ୍ଡ ରଥଯାତ୍ରା ଆକାଶ ମାର୍ଗ ଦର୍ଶନ", "Puri Dham", "puri",
                "sankirtan", "Ratha Yatra & Harinam", "2024", "assets/images/puri-badadanda-rath-yatra-aerial-darshan.jpg",
                "Spectacular aerial night view of holy Nandighosha, Taladhwaja, and Darpadalana chariots on Badadanda surrounded by lakhs of chanting devotees before illuminated Srimandir.",
                "Grand Road (Badadanda), Puri",
                Arrays.asList("Puri", "Ratha Yatra", "Badadanda", "Aerial Darshan", "Harinam")),
            new ActivityPhoto("photo-puri-1", "ଶ୍ରୀକ୍ଷେତ୍ର ସିଂହଦ୍ୱାର ପ୍ରତିଦିନ ସଂକୀର୍ତ୍ତନ ମଣ୍ଡଳୀ ଓ ହରିନାମ", "Puri Dham", "puri",
                "sankirtan", "Harinam Sankirtan", "2024", "assets/images/puri-singhadwara-daily-sankirtan-mandali.jpg",
                "Daily divine Harinam Sankirtan at holy Sri Jagannath Mandir Singhadwara with senior acharyas and rural mandalis.",
                "Singhadwara & Aruna Stambha, Sri Jagannath Temple, Puri",
                Arrays.asList("Puri", "Singhadwara", "Argus News", "Harinam Sankirtan")),
            new ActivityPhoto("photo-puri-2", "ପୁରୀ ବଡ଼ଦାଣ୍ଡ ମହିଳା ସଂକୀର୍ତ୍ତନ ମହା ଶୋଭାଯାତ୍ରା", "Puri Dham", "puri",
                "sankirtan", "Harinam Sankirtan", "2024", "assets/images/puri-badadanda-women-sankirtan-shobhayatra.jpg",
                "Hundreds of traditional women sankirtan artistes in traditional attire performing Harinam and playing gini on Grand Road.",
                "Badadanda, Puri",
                Arrays.asList("Puri", "Women Mandali", "Shobhayatra", "Badadanda")),
            new ActivityPhoto("photo-puri-3", "‘ଅର୍ଗସ ନ୍ୟୁଜ’ରେ ଶ୍ରୀ ଶ୍ରୀ ଜଗନ୍ନାଥ ନାମ ସଂକୀର୍ତ୍ତନ ଲୋକକଳା ପରିଷଦ", "Puri Dham", "puri",
                "satsang", "Media Feature", "2024", "assets/images/puri-argus-news-parisad-official-broadcast.jpg",
                "Official television broadcast feature honoring Sri Sri Jagannath Nam Sankirtan Loka Kala Parisad and its leadership.",
                "Srikhetra Puri",
                Arrays.asList("Puri", "Argus News", "Official Feature", "State Leadership")),
            new ActivityPhoto("photo-puri-4", "ପୁରୀ ବଡ଼ଦାଣ୍ଡରେ ପରିଷଦ ନେତୃତ୍ୱଙ୍କ ଗଣମାଧ୍ୟମ ବକ୍ତବ୍ୟ", "Puri Dham", "puri",
                "satsang", "Media Address", "2024", "assets/images/puri-badadanda-leadership-media-interview.jpg",
                "Parishad leadership addressing media on Puri Badadanda regarding statewide kirtaniyas welfare and cultural patronization.",
                "Badadanda, Puri",
                Arrays.asList("Puri", "Media Interview", "Leadership", "Badadanda")),
            new ActivityPhoto("photo-puri-video-1", "‘ଆର୍ଗସ ନ୍ୟୁଜ’ ପ୍ରସାରଣ — ଶ୍ରୀକ୍ଷେତ୍ର ସିଂହଦ୍ୱାର ପ୍ରତିଦିନ ସଂକୀର୍ତ୍ତନ (Live Video)", "Puri Dham", "puri",
                "sankirtan", "🎥 Live Broadcast Video (Argus News)", "2024", "assets/images/puri-singhadwara-daily-sankirtan-mandali.jpg",
                "Official television broadcast on Argus News: Rural and state sankirtan mandalis performing daily devotional kirtan with mridanga and kartal before holy Singhadwara and Aruna Stambha of Sri Jagannath Mandir.",
                "Singhadwara & Aruna Stambha, Sri Jagannath Temple, Puri",
                Arrays.asList("Puri", "Argus News", "Live Video", "Singhadwara", "Harinam Sankirtan")),
            new ActivityPhoto("photo-puri-video-2", "‘ଆର୍ଗସ ନ୍ୟୁଜ’ ପ୍ରସାରଣ — ପୁରୀ ବଡ଼ଦାଣ୍ଡ ମହିଳା ଓ ଗ୍ରାମୀଣ ସଂକୀର୍ତ୍ତନ ଶୋଭାଯାତ୍ରା (Live Video)", "Puri Dham", "puri",
                "sankirtan", "🎥 Live Broadcast Video (Argus News)", "2024", "assets/images/puri-badadanda-women-sankirtan-shobhayatra.jpg",
                "Spectacular live coverage on Argus News: Hundreds of women sankirtaniyas in traditional attire performing Harinam along Puri Badadanda, with mridanga acharyas and on-field leadership interview on traditional artists patronage.",
                "Grand Road (Badadanda), Puri",
                Arrays.asList("Puri", "Argus News", "Live Video", "Women Mandali", "Shobhayatra", "Badadanda")),
            new ActivityPhoto("photo-puri-5", "ପୁରୀ ସାଂସଦ ଡଃ ସମ୍ବିତ ପାତ୍ରଙ୍କ ସହ ସୌଜନ୍ୟମୂଳକ ସାକ୍ଷାତ ଓ ସମ୍ବର୍ଦ୍ଧନା", "Puri Dham", "puri",
                "satsang", "Official Dignitary Meet", "2025", "assets/images/puri-mp-sambit-patra-felicitation.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain, senior saints, and delegation honoring Hon'ble Puri MP Dr. Sambit Patra with sacred Jagannath Dham literature and traditional uttariya.",
                "Conference Hall, Puri",
                Arrays.asList("Puri", "Sambit Patra", "MP Puri", "Official Meet", "Felicitation")),
            new ActivityPhoto("photo-puri-6", "ପୁରୀରେ ପ୍ରଶାସନିକ ଅଧିକାରୀ ଓ ସାଧୁସନ୍ଥଙ୍କ ସହ ସଂକୀର୍ତ୍ତନ ଆଲୋଚନା", "Puri Dham", "puri",
                "satsang", "Official Meeting", "2025", "assets/images/puri-administrative-dignitary-delegation.jpg",
                "State President Sri Sidhartha Sankar Swain along with senior saint and Parishad representative honoring an administrative dignitary with traditional Sambalpuri uttariya in Puri.",
                "Puri Dham",
                Arrays.asList("Puri", "Administration", "Official Meeting", "Leadership")),
            new ActivityPhoto("photo-puri-7", "ପୁରୀ ଜିଲ୍ଲାପାଳ ଶ୍ରୀ ଦିବ୍ୟଜ୍ୟୋତି ପରିଡ଼ା, IASଙ୍କୁ ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ମହାସଂକୀର୍ତ୍ତନ ନିମନ୍ତ୍ରଣ ପତ୍ର ଓ ଉତ୍ତରୀୟ ଅର୍ପଣ", "Puri Dham", "puri",
                "satsang", "Official Collector Meet", "2025", "assets/images/puri-dignitary-invitation-uttariya.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain, senior saint, and organizers presenting an official Odia invitation letter and traditional uttariya to Puri District Collector & Magistrate Sri Dibyajyoti Parida, IAS for Srikhetra Puri Sankirtan.",
                "Collectorate Office, Puri Dham",
                Arrays.asList("Puri", "Dibyajyoti Parida", "Collector Puri", "IAS", "Invitation", "Uttariya")),
            new ActivityPhoto("photo-puri-video-3", "ଶ୍ରୀମନ୍ଦିର ସିଂହଦ୍ୱାର ସମ୍ମୁଖରେ ନାମ ସଂକୀର୍ତ୍ତନ ଶୁଭାରମ୍ଭ — ଭକ୍ତ ସମାବେଶ (Live Video)", "Puri Dham", "puri",
                "sankirtan", "🎥 Live HD Video (Srimandir Singhadwara)", "2025", "assets/images/puri-srimandir-singhadwara-sankirtan-flag-poster.jpg",
                "Devotional live footage (01m 26s) right before Sri Jagannath Mandir Singhadwara & Aruna Stambha in Puri: Hundreds of women kirtaniyas and village mandalis led by State President Sri Sidhartha Sankar Swain singing Harinam Sankirtan.",
                "Singhadwara & Aruna Stambha, Srimandir, Puri",
                Arrays.asList("Puri", "Srimandir", "Singhadwara", "Live Video", "Shubarambha", "Harinam Sankirtan")),
            new ActivityPhoto("photo-puri-video-4", "ପୁରୀ ଶ୍ରୀଜଗନ୍ନାଥ ମନ୍ଦିର ଅନିର୍ଦ୍ଦିଷ୍ଟ କାଳୀନ ସଂକୀର୍ତ୍ତନ ଶୁଭାରମ୍ଭ (Live Video)", "Puri Dham", "puri",
                "sankirtan", "🎥 Live HD Video (Srimandir Launch)", "2025", "assets/images/puri-srimandir-sankirtan-banner-poster.jpg",
                "Live ground darshan (37s) showing devotees holding the official Parishad banner for the continuous Harinam Sankirtan mission at Srikhetra Puri Sri Jagannath Mandir.",
                "Badadanda & Srimandir East Gate, Puri",
                Arrays.asList("Puri", "Srimandir", "Banner Launch", "Live Video", "Badadanda")),
            new ActivityPhoto("photo-puri-video-5",
                "ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ସନ୍ଧ୍ୟା ମହାସଂକୀର୍ତ୍ତନ, ବିଶାଳ ଶ୍ରୀରାମ ବିଗ୍ରହ ଦର୍ଶନ ଓ ମଣ୍ଡପ ପୂଜା (Live Video)",
                "Puri Dham", "puri", "sankirtan", "🎥 Live HD Video (Mandap & Darshan)", "2025",
                "assets/images/puri-sankirtan-ram-mandir-mandap-poster.jpg",
                "Evening devotional gathering (01m 31s) in Puri showcasing thousands of devotees before a grand Sri Rama Vigraha, garlanded mandap pillared hall, elders leading Harinam Sankirtan chants, homa-kunda, deepa, and temple puja rituals.",
                "Mandap Peetha, Puri Dham",
                Arrays.asList("Puri", "Sri Rama Darshan", "Mandap Sankirtan", "Live Video", "Sandhya Puja")),
            new ActivityPhoto("photo-puri-8",
                "ନୀଳାଚଳ ଆଶ୍ରମରେ ସାଧୁସନ୍ଥ ଓ ଭକ୍ତବୃନ୍ଦଙ୍କ ମହାପ୍ରସାଦ ଅନ୍ନଦାନ ସେବା (ପଂକ୍ତି ଭୋଜନ)",
                "Puri Dham", "puri", "annadan", "Annadan & Prasad Seva", "2026",
                "assets/images/puri-nilachala-mahaprasad-annadan-seva-1.jpg",
                "Sadhus, saints, youth sevaks, and devotees seated in orderly pangat rows inside the decorated ashram courtyard receiving warm sacred Mahaprasad & Annadan Seva in Puri.",
                "Nilachala Ashram, Puri Dham",
                Arrays.asList("Puri", "Annadan", "Mahaprasad", "Sadhu Seva", "Pangat")),
            new ActivityPhoto("photo-puri-9",
                "ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ସନ୍ଥସମାବେଶ ଓ ସାମୂହିକ ପ୍ରସାଦ ସେବନ ପଂକ୍ତି",
                "Puri Dham", "puri", "annadan", "Annadan & Prasad Seva", "2026",
                "assets/images/puri-nilachala-mahaprasad-annadan-seva-2.jpg",
                "Senior saffron-clad saints, Vaishnava devotees, and local youths dining together with reverence on brass thalis in congregational Mahaprasad seva at Puri.",
                "Nilachala Ashram, Puri Dham",
                Arrays.asList("Puri", "Annadan", "Saints", "Community Seva")),
            new ActivityPhoto("photo-puri-10",
                "ପବିତ୍ର ମଠ ପ୍ରାଙ୍ଗଣରେ କଦଳୀ ପତ୍ରରେ ସାଧୁସନ୍ଥ ମହାପ୍ରସାଦ ସେବା",
                "Puri Dham", "puri", "annadan", "Matha Prasad Seva", "2026",
                "assets/images/puri-matha-sadhu-sammelan-prasad-seva.jpg",
                "Venerable saints, Vaishnavas, and elders seated upon traditional banana leaves inside an ancient whitewashed Puri Matha courtyard beneath sacred Tulasi and coconut palms.",
                "Ancient Matha Courtyard, Puri Dham",
                Arrays.asList("Puri", "Matha Seva", "Sadhu Sammelan", "Banana Leaf Prasad")),
            new ActivityPhoto("photo-puri-11",
                "ଗଜପତି ଦିବ୍ୟସିଂହ ଦେବ ୩୪ ଅଙ୍କ ଶିଳାସ୍ତମ୍ଭ ସ୍ଥାପନା ଓ ପବିତ୍ର ପୂଜା ସେବା",
                "Puri Dham", "puri", "satsang", "Heritage Plaque & Consecration", "2026",
                "assets/images/puri-gajapati-divyasingha-deba-shila-stambha-seva.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain and devotees holding an engraved Odia marble plaque (\"ଗଜପତି ଦିବ୍ୟସିଂହ ଦେବ • ୩୪ ଅଙ୍କ ଶେଷ ୩୧ ଦିନ • ୦୪.୧୧.୨୬\") alongside a senior sadhu consecrating a stone pedestal in Puri.",
                "Heritage Peetha, Puri Dham",
                Arrays.asList("Puri", "Gajapati Dibyasingha Deba", "Heritage Plaque", "Consecration")),
            new ActivityPhoto("photo-puri-video-6",
                "‘ଆର୍ଗସ ନ୍ୟୁଜ’ — ଏଣିକି ପୁରୀରେ ଦୈନିକ ହେବ ନାମ ସଂକୀର୍ତ୍ତନ (ବଡ଼ସନ୍ଥ ମଠ ସାମ୍ବାଦିକ ସମ୍ମିଳନୀ - Live Video)",
                "Puri Dham", "puri", "sankirtan", "🎥 Live Broadcast Video (Argus News)", "2026",
                "assets/images/puri-argus-news-daily-sankirtan-badasantha-matha-poster.jpg",
                "Official Argus News television broadcast (01m 31s) from Badasantha Matha, Puri featuring Matha Mahanta Sri Dibyananda Maharaj and Parishad Working President Sri Sidhartha Sankar Swain announcing daily Harinam Sankirtan across 314 blocks of Odisha.",
                "Badasantha Matha, Puri Dham",
                Arrays.asList("Puri", "Argus News", "Badasantha Matha", "Live Video", "Daily Sankirtan")),
            new ActivityPhoto("photo-puri-video-7",
                "ଶ୍ରୀକ୍ଷେତ୍ର ପୁରୀ ନଗର ସଂକୀର୍ତ୍ତନ ଓ ପବିତ୍ର ଧ୍ୱଜା ଶୋଭାଯାତ୍ରା (Live Video)",
                "Puri Dham", "puri", "sankirtan", "🎥 Live HD Video (Nagar Shobhayatra)", "2026",
                "assets/images/puri-sankirtan-nagar-shobhayatra-street-poster.jpg",
                "Authentic ground clip showing synchronized rows of kirtan youth artistes in yellow dhotis and red kurtas marching with saffron-red flags and the official Parishad banner.",
                "Main Avenue, Puri",
                Arrays.asList("Puri", "Nagar Sankirtan", "Shobhayatra", "Live Video", "Youth Mandali")),
            new ActivityPhoto("photo-puri-video-8",
                "ଶ୍ରୀକ୍ଷେତ୍ର ମହୋଦଧି ଗୋବିନ୍ଦ ଦ୍ୱାଦଶୀ ପବିତ୍ର ସ୍ନାନ ଓ ୧୦୮ କୁମ୍ଭ ପଞ୍ଚାମୃତ ଅର୍ପଣ — OTV (Live Video)",
                "Puri Dham", "puri", "satsang", "🎥 Live Broadcast Video (OTV News)", "2026",
                "assets/images/puri-mahodadhi-gobinda-dwadashi-panchamruta-snana-otv-poster.jpg",
                "Full 04m 28s OdishaTV (OTV) ground broadcast from Puri Mahodadhi Sea Beach on Gobinda Dwadashi featuring Barachhata Matha Mahavir Vigraha, Mahaprabhu Agyanmala, 108 Kumbha Panchamruta procession, senior saints, and State President Sri Sidhartha Sankar Swain.",
                "Mahodadhi Sea Beach, Puri Dham",
                Arrays.asList("Puri", "OTV News", "Mahodadhi Snana", "Gobinda Dwadashi", "Live Video", "Sadhu Sammelan")),
            new ActivityPhoto("photo-puri-12",
                "ପୁରୀ ଆରକ୍ଷୀ ଅଧୀକ୍ଷକ (SP) ଓ ଓଡ଼ିଶା ପୋଲିସ୍‌ ଅଧିକାରୀଙ୍କ ସହ ସୌଜନ୍ୟମୂଳକ ସାକ୍ଷାତ",
                "Puri Dham", "puri", "satsang", "Official Police Meet", "2026",
                "assets/images/puri-sp-office-police-superintendent-meeting.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain and senior Vaishnava saint presenting ceremonial Sambalpuri uttariya and Parishad literature to the senior Odisha Police IPS Officer at the Superintendent of Police Office in Puri for peaceful Sankirtan procession coordination.",
                "Superintendent of Police (SP) Office, Puri",
                Arrays.asList("Puri", "Odisha Police", "SP Office", "IPS", "Official Meeting", "Uttariya")),

            // 2. Malkangiri (Authentic Ground Meeting Photos)
            new ActivityPhoto("photo-malkangiri-1", 
                "ମହାସଂକୀର୍ତ୍ତନ ଲୋକକଳା ସମାବେଶ ଶୋଭାଯାତ୍ରା (Maha Sankirtan Loka Kala Samabesa Procession)", 
                "Malkangiri", "malkangiri", "sankirtan", "Harinam Sankirtan", "2024", 
                "assets/images/malkangiri-sankirtan-samabesa-procession.jpg",
                "President Sri Sidhartha Sankar Swain and parishad sevaks carrying Sri Jagannath Mahaprabhu portraits with the official Malkangiri District Samabesa banner in grand street procession.",
                "DNK Road & Main Avenue, Malkangiri Town",
                Arrays.asList("Malkangiri", "Maha Samabesa", "Shobhayatra", "Sri Jagannath")),

            new ActivityPhoto("photo-malkangiri-2", 
                "ନଗର ସଂକୀର୍ତ୍ତନ ଓ ପରିକ୍ରମା (Nagar Sankirtan & Samabesa Parikrama)", 
                "Malkangiri", "malkangiri", "sankirtan", "Harinam Sankirtan", "2024", 
                "assets/images/malkangiri-nagar-kirtan-parikrama.jpg",
                "Grand congregational Harinam Sankirtan procession through Malkangiri town with traditional dhol, mridanga, and sound seva vehicles.",
                "Malkangiri Town & Gramin Peetha",
                Arrays.asList("Malkangiri", "Nagar Kirtan", "Parikrama")),

            new ActivityPhoto("photo-malkangiri-3", 
                "ଭକ୍ତବୃନ୍ଦ ଓ ସେବକ ସମାବେଶ ରାଲି (Malkangiri Bhakta & Sevak Assembly)", 
                "Malkangiri", "malkangiri", "lok-kala", "Lok Kala & Cultural Seva", "2024", 
                "assets/images/malkangiri-devotees-rally-seva.jpg",
                "Devotees, village mothers in traditional yellow-red sarees, and youth volunteers actively participating in the district cultural congregation.",
                "Malkangiri Cultural Ground",
                Arrays.asList("Malkangiri", "Bhakta Rally", "Lok Kala", "Youth Seva")),

            new ActivityPhoto("photo-malkangiri-4", 
                "ସତସଙ୍ଗ ଓ ସାଙ୍ଗଠନିକ ଆଲୋଚନା (Satsang & Organization Meeting)", 
                "Malkangiri", "malkangiri", "satsang", "Satsang & Seva Planning", "2024", 
                "assets/images/malkangiri-maha-samabesa-gathering.jpg",
                "Devotees and committee members offering pranam and discussing district-wide expansion of village Sankirtan mandalis and Loka Kala preservation.",
                "District Parishad Sabhaghar, Malkangiri",
                Arrays.asList("Malkangiri", "Satsang", "Meeting", "Sankirtan Mandali")),

            new ActivityPhoto("photo-malkangiri-5", 
                "ହରିବୋଲ ଧ୍ୱନି ଓ ସଂକୀର୍ତ୍ତନ ମୁଦ୍ରା (Harinam Sankirtan & Divine Hand Raising)", 
                "Malkangiri", "malkangiri", "sankirtan", "Harinam Sankirtan", "2024", 
                "assets/images/malkangiri-harinam-kirtan-jai-jagannath.jpg",
                "Devotees raising both arms with holy coconut offering in traditional sankirtan ecstasy, chanting 'Hari Bol! Jai Jagannath!' before the parishad banner.",
                "Malkangiri Main Avenue, Malkangiri Town",
                Arrays.asList("Malkangiri", "Hari Bol", "Sankirtan Mudra", "Jai Jagannath")),

            new ActivityPhoto("photo-malkangiri-6", 
                "ମାଲକାନଗିରି ପରିଷଦ ବ୍ୟାନର ଓ ଭକ୍ତ ସମାବେଶ (Parishad Banner & Devotee Gathering)", 
                "Malkangiri", "malkangiri", "lok-kala", "Lok Kala & Cultural Seva", "2024", 
                "assets/images/malkangiri-samabesa-banner-bhaktas.jpg",
                "Parishad members and local devotees gathered before the official banner showcasing Sri Jagannath deities and district dignitaries.",
                "Malkangiri Town Seva Peetha",
                Arrays.asList("Malkangiri", "Banner", "Devotees", "Lok Kala")),
            new ActivityPhoto("photo-malkangiri-video-1",
                "ମାଲକାନଗିରି ଗ୍ରାମୀଣ ପାଦପ୍ରକ୍ଷାଳନ ସ୍ୱାଗତ, ତୁଳସୀ ଚଉରା ପ୍ରଣାମ ଓ ମନ୍ଦିର ପରିକ୍ରମା (Live Video)",
                "Malkangiri", "malkangiri", "sankirtan", "🎥 Live HD Video (Gramin Seva Yatra)", "2025",
                "assets/images/malkangiri-gramin-temple-parikrama-poster.jpg",
                "Authentic ground video (02m 33s) from rural Malkangiri: Traditional Padaprakshalan and floral welcome of Parishad State President Sri Sidhartha Sankar Swain by village women devotees, Shankhadhwani Harinam Sankirtan procession, Tulasi Chaura Sashtanga Pranam, and temple parikrama.",
                "Gramin Temple Peetha, Malkangiri",
                Arrays.asList("Malkangiri", "Gramin Yatra", "Live Video", "Padaprakshalan", "Temple Parikrama")),
            new ActivityPhoto("photo-malkangiri-video-2",
                "ମାଲକାନଗିରି ମହାସଂକୀର୍ତ୍ତନ ଓ ଲୋକକଳା ସମାବେଶ ଶୋଭାଯାତ୍ରା (Live Video)",
                "Malkangiri", "malkangiri", "sankirtan", "🎥 Live HD Video (District Samabesa)", "2024",
                "assets/images/malkangiri-sankirtan-samabesa-procession.jpg",
                "Authentic ground video from the Malkangiri District Samabesa featuring President Sri Sidhartha Sankar Swain, sevaks, and local devotees in grand Harinam Sankirtan procession with traditional mridanga and dhol.",
                "Malkangiri Town, Malkangiri",
                Arrays.asList("Malkangiri", "Maha Samabesa", "Live Video", "Nagar Sankirtan")),
            new ActivityPhoto("photo-malkangiri-7",
                "ମାଲକାନଗିରି ଜିଲ୍ଲା ନେତୃତ୍ୱ — ସଭାପତି ଓ ସମ୍ପାଦକ (District Leadership)",
                "Malkangiri", "malkangiri", "satsang", "District Leadership", "2025",
                "assets/images/malkangiri-district-leadership-president-secretary.jpg",
                "Malkangiri District unit leadership record featuring District President Sri Ramachandra Gouda and District Secretary Sri Rama Chandra Majhi beside the sacred Tulasi Chaura.",
                "Malkangiri District Headquarters",
                Arrays.asList("Malkangiri", "Leadership", "President", "Secretary", "Tulasi Chaura")),
            new ActivityPhoto("photo-malkangiri-8",
                "ଚିତ୍ରକୋଣ୍ଡା ବ୍ଲକ୍ — ସଂକୀର୍ତ୍ତନ ମଣ୍ଡଳୀ ଓ ଲୋକକଳା ଦଳ (Chitrakonda Block)",
                "Malkangiri", "malkangiri", "lok-kala", "Block Sankirtan & Lok Kala", "2025",
                "assets/images/malkangiri-block-chitrakonda-mandali-folk-arts.jpg",
                "Official Chitrakonda Block Parishad sheet documenting village kirtan mandalis, temple gatherings, and traditional tribal folk dance troupes across Chitrakonda.",
                "Chitrakonda Block, Malkangiri",
                Arrays.asList("Malkangiri", "Chitrakonda", "Sankirtan Mandali", "Lok Kala", "Tribal Folk Dance")),
            new ActivityPhoto("photo-malkangiri-9",
                "ଖଇରପୁଟ ବ୍ଲକ୍ — ମା’ ମଉଳି ମଣ୍ଡଳୀ ଓ ବଣ୍ଡା ପରମ୍ପରା (Khairput Block)",
                "Malkangiri", "malkangiri", "lok-kala", "Block Sankirtan & Bonda Heritage", "2025",
                "assets/images/malkangiri-block-khairput-mandali-bonda-heritage.jpg",
                "Khairput Block documentation sheet featuring Maa Mauli Sankirtan Mandali Kata Meta (02-05-2025), community kirtan assemblies, and traditional Bonda folk dance.",
                "Khairput & Kata Meta, Malkangiri",
                Arrays.asList("Malkangiri", "Khairput", "Kata Meta", "Bonda Heritage", "Maa Mauli Mandali")),
            new ActivityPhoto("photo-malkangiri-10",
                "କାଲିମେଳା ବ୍ଲକ୍ — ହରିନାମ ସଂକୀର୍ତ୍ତନ ଓ ବଣ୍ଡା ନୃତ୍ୟ (Kalimela Block)",
                "Malkangiri", "malkangiri", "lok-kala", "Block Sankirtan & Bonda Dance", "2025",
                "assets/images/malkangiri-block-kalimela-sankirtan-bonda-dance.jpg",
                "Kalimela Block Parishad sheet displaying Harinam Sankirtan congregations, saree-clad mridanga troupes, traditional Bonda Dance, and indigenous cultural costumes.",
                "Kalimela Block, Malkangiri",
                Arrays.asList("Malkangiri", "Kalimela", "Bonda Dance", "Mridanga", "Harinam Sankirtan")),
            new ActivityPhoto("photo-malkangiri-11",
                "ମାଲକାନଗିରି ବ୍ଲକ୍ — ମଣ୍ଡଳୀ ସମାବେଶ ଓ ବାଦ୍ୟକର ଦଳ (Malkanagiri Block)",
                "Malkangiri", "malkangiri", "sankirtan", "Block Mandali & Percussion", "2025",
                "assets/images/malkangiri-block-malkanagiri-mandali-drummers.jpg",
                "Malkanagiri Block compilation showcasing stage assemblies, temple groups, white-plumed traditional drummers and dancers, and women kirtan mandalis.",
                "Malkanagiri Block, Malkangiri",
                Arrays.asList("Malkangiri", "Malkanagiri Block", "Women Mandali", "Traditional Drummers")),
            new ActivityPhoto("photo-malkangiri-12",
                "କୋରୁକୋଣ୍ଡା ବ୍ଲକ୍ — ପ୍ରମାଣପତ୍ର ବଣ୍ଟନ ଓ ଲୋକନୃତ୍ୟ (Korukonda Block)",
                "Malkangiri", "malkangiri", "satsang", "Mandali Felicitations & Folk Arts", "2025",
                "assets/images/malkangiri-block-korukonda-certificates-folk-arts.jpg",
                "Korukonda Block documentation collage highlighting Parishad certificate lineups, temple kirtan groups, and traditional Bonda and indigenous folk troupes.",
                "Korukonda Block, Malkangiri",
                Arrays.asList("Malkangiri", "Korukonda", "Certificates", "Bonda Folk Arts")),
            new ActivityPhoto("photo-malkangiri-13",
                "ପଡ଼ିଆ ବ୍ଲକ୍ — ମଣ୍ଡଳୀ ପ୍ରମାଣପତ୍ର ଓ ଆଦିବାସୀ ସଂସ୍କୃତି (Podia Block)",
                "Malkangiri", "malkangiri", "satsang", "Mandali Certificates & Heritage", "2025",
                "assets/images/malkangiri-block-podia-certificates-mandali.jpg",
                "Podia Block Parishad compilation showcasing official mandali certificate distribution lineups, pandal leaders, and local tribal cultural heritage.",
                "Podia Block, Malkangiri",
                Arrays.asList("Malkangiri", "Podia", "Certificates", "Mandali Seva", "Tribal Heritage")),
            new ActivityPhoto("photo-malkangiri-14",
                "ମାଥିଲି ବ୍ଲକ୍ — ମହିଳା ସଂକୀର୍ତ୍ତନ ଓ ସିମଲ ଟୁଡୁ ଲୋକଦଳ (Mathili Block)",
                "Malkangiri", "malkangiri", "lok-kala", "Women Mandali & Folk Troupe", "2025",
                "assets/images/malkangiri-block-mathili-women-mandali-folk-troupe.jpg",
                "Mathili Block collage highlighting women sankirtan mandalis in pink and yellow sarees alongside the Simal Tudu traditional dhol and tribal folk dance troupe.",
                "Mathili Block, Malkangiri",
                Arrays.asList("Malkangiri", "Mathili", "Women Mandali", "Simal Tudu", "Dhol Folk Dance")),

            // 3. Koraput (Real Photos from Official District Samabesa)
            new ActivityPhoto("photo-koraput-1", "ଜୟପୁର ଶ୍ରୀ ଜଗନ୍ନାଥ ମନ୍ଦିରରୁ ନଗର ସଂକୀର୍ତ୍ତନ ଶୋଭାଯାତ୍ରା", "Koraput", "koraput",
                "sankirtan", "Harinam Sankirtan", "2024", "assets/images/koraput-jeypore-nagar-sankirtan-shobhayatra.jpg",
                "Massive street shobhayatra from holy Jeypore Jagannath temple with thousands of devotees, senior MLAs, and Parishad leadership.",
                "Main Road & Dussehra Padia, Jeypore, Koraput",
                Arrays.asList("Koraput", "Jeypore", "Nagar Sankirtan", "Shobhayatra")),
            new ActivityPhoto("photo-koraput-2", "ଜିଲ୍ଲାପାଳଙ୍କ ସହ ପ୍ରଶାସନିକ ଆଲୋଚନା ଓ ନିମନ୍ତ୍ରଣ", "Koraput", "koraput",
                "satsang", "Official Meeting", "2024", "assets/images/koraput-collector-meeting.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain and delegation meeting Koraput Collector Shri Manoj Satyawan Mahajan, IAS.",
                "Collectorate Office, Koraput",
                Arrays.asList("Koraput", "District Collector", "Official Meeting")),
            new ActivityPhoto("photo-koraput-3", "ଚଢେଇଆ-ଚଢେଇଆଣୀ ପାରମ୍ପରିକ ଲୋକକଳା ସଂରକ୍ଷଣ", "Koraput", "koraput",
                "lok-kala", "Lok Kala & Music", "2024", "assets/images/koraput-chadeia-dance-awareness.jpg",
                "Revival and preservation of authentic tribal Chadeia-Chadeiani folk dance and music across Koraput district villages.",
                "Kotpad & Jeypore Cultural Mandap, Koraput",
                Arrays.asList("Koraput", "Chadeia Dance", "Lok Kala", "Tribal Art")),
            new ActivityPhoto("photo-koraput-4", "‘ଆର୍ଗସ ନ୍ୟୁଜ’ରେ ଆଦିବାସୀ ଲୋକନୃତ୍ୟ ସଚେତନତା", "Koraput", "koraput",
                "lok-kala", "Lok Kala & Music", "2024", "assets/images/koraput-chadeia-dance-broadcast-thumb.jpg",
                "Argus News television broadcast coverage of traditional Chadeia-Chadeiani tribal folk dance awareness performance supported by Parishad.",
                "District Cultural Awareness Venue, Koraput",
                Arrays.asList("Koraput", "Argus News", "Chadeia Dance", "Lok Kala", "Awareness")),
            new ActivityPhoto("photo-koraput-video-1", "ଜୟପୁର ଦଶହରା ପଡ଼ିଆ ଜିଲ୍ଲା ସ୍ତରୀୟ ସଂକୀର୍ତ୍ତନ ମହାସମାବେଶ — ବିଧାୟକ ତାରା ପ୍ରସାଦ ବାହିନୀପତି (Live Video)", "Koraput", "koraput",
                "sankirtan", "🎥 Live HD Video (UD Media News)", "2024", "assets/images/koraput-sambad-mahasamabesa-darshan.jpg",
                "Full 9m37s live coverage by UD Media News from Dussehra Padia, Jeypore (22 April 2024): Reception of Chief Guest Jeypore MLA Shri Tara Prasad Bahinipati, ceremonial Pradeep Prajwalan & Jagannath Puja with State President Sri Sidhartha Sankar Swain, and ecstatic Radhe Radhe Harinam Sankirtan with thousands of devotees.",
                "Dussehra Padia, Jeypore, Koraput",
                Arrays.asList("Koraput", "Jeypore", "UD Media News", "Live Video", "Tara Prasad Bahinipati", "Mahasamabesa")),
            new ActivityPhoto("photo-koraput-video-2", "‘ଆର୍ଗସ ନ୍ୟୁଜ’ରେ ଆଦିବାସୀ ଚଢେଇଆ-ଚଢେଇଆଣୀ ଲୋକନୃତ୍ୟ ସଚେତନତା (Live Video)", "Koraput", "koraput",
                "lok-kala", "🎥 Live HD Video (Argus News)", "2024", "assets/images/koraput-chadeia-dance-broadcast-thumb.jpg",
                "Official television broadcast on Argus News: Traditional Chadeia-Chadeiani tribal folk dance awareness performance showcasing indigenous artistes, folk music, and cultural revival under the patronage of Sri Sri Jagannath Nam Sankirtan Loka Kala Parishad Odisha.",
                "District Cultural Awareness Venue, Koraput",
                Arrays.asList("Koraput", "Argus News", "Live Video", "Chadeia Dance", "Lok Kala")),
            new ActivityPhoto("photo-koraput-video-3", "କୋରାପୁଟ ବିଶାଳ ସମାବେଶ ଓ ଗଣମାଧ୍ୟମ ବକ୍ତବ୍ୟ — ଅଧ୍ୟକ୍ଷ ଶ୍ରୀ ସିଦ୍ଧାର୍ଥ ଶଙ୍କର ସ୍ୱାଇଁ (Live Video)", "Koraput", "koraput",
                "satsang", "🎥 Live HD Video (Media Address)", "2025", "assets/images/koraput-press-address-seva-samavesh-poster.jpg",
                "Full 04m 25s live media address from the massive Koraput congregation with State President Sri Sidhartha Sankar Swain speaking to OTV, Kalinga TV, Argus News, Kanak News & MK News before thousands of women devotees in pink sarees, outlining welfare & education seva across all 14 blocks of Koraput.",
                "Koraput District Congregation Ground",
                Arrays.asList("Koraput", "Press Address", "Live Video", "Seva Trust", "14 Blocks", "Media Coverage")),

            // 4. Nabarangpur (Real Photos from Official District Samabesa)
            new ActivityPhoto("photo-nabrangpur-1", "ଜିଲ୍ଲାସ୍ତରୀୟ ସଂକୀର୍ତ୍ତନ ଓ ଲୋକ କଳା ମହା ଶୋଭାଯାତ୍ରା", "Nabarangpur", "nabrangpur",
                "sankirtan", "Harinam Sankirtan", "2024", "assets/images/nabarangpur-shobhayatra-nagar-parikrama.jpg",
                "Spectacular street procession of 328 village kirtan groups dancing with khol, kartal, jhanja, and saffron flags along Nabarangpur main thoroughfares.",
                "Main Road & Mini Stadium, Nabarangpur",
                Arrays.asList("Nabarangpur", "Shobhayatra", "328 Mandalis", "Harinam")),
            new ActivityPhoto("photo-nabrangpur-2", "ଆଦିବାସୀ ପାରମ୍ପରିକ ଲୋକକଳା ଓ ନୃତ୍ୟ ସଂରକ୍ଷଣ", "Nabarangpur", "nabrangpur",
                "lok-kala", "Lok Kala & Tribal Art", "2024", "assets/images/nabarangpur-prameya-tribal-dance.jpg",
                "Preservation of indigenous culture: tribal artistes performing traditional Rinjha, Dhemsa, and Desia folk dances alongside Harinam Sankirtan.",
                "PM Shri Raja Chaitanya Deb Ground, Nabarangpur",
                Arrays.asList("Nabarangpur", "Tribal Dance", "Dhemsa", "Lok Kala")),
            new ActivityPhoto("photo-nabrangpur-3", "ଜିଲ୍ଲାପାଳଙ୍କ ସହ ଆଲୋଚନା ଓ ଉତ୍ତରୀୟ ପ୍ରଦାନ", "Nabarangpur", "nabrangpur",
                "satsang", "Official Meeting", "2024", "assets/images/nabarangpur-collector-meeting.jpg",
                "Parishad leadership presenting ceremonial Uttariya to District Collector & Magistrate Shri Maheswar Swain, IAS.",
                "Collectorate Office, Nabarangpur",
                Arrays.asList("Nabarangpur", "District Collector", "Official Meeting")),
            new ActivityPhoto("photo-nabrangpur-4", "ମାନ୍ୟବର କ୍ୟାବିନେଟ ମନ୍ତ୍ରୀ ଶ୍ରୀ ନିତ୍ୟାନନ୍ଦ ଗଣ୍ଡଙ୍କୁ ସ୍ମାରକପତ୍ର ପ୍ରଦାନ", "Nabarangpur", "nabrangpur",
                "satsang", "Ministerial Meeting", "2024", "assets/images/nabarangpur-minister-memorandum-review.jpg",
                "Parishad delegation and kirtan leaders presenting memorandum and demand letter to Hon’ble Cabinet Minister Shri Nityananda Gond (Minister of School & Mass Education, ST & SC Development, Minorities & Backward Classes Welfare, Govt. of Odisha) for rural sankirtan welfare.",
                "District Samabesa Venue, Nabarangpur",
                Arrays.asList("Nabarangpur", "Nityananda Gond", "Cabinet Minister", "Memorandum", "Sankirtan Seva")),

            // 5. Dhenkanal (Real Press Coverage, Govt Orders & Ground Archives)
            new ActivityPhoto("photo-dhenkanal-1", "ଢେଙ୍କାନାଳ ଜିଲ୍ଲା ସଂକୀର୍ତ୍ତନ ମହାସମାବେଶ ସରକାରୀ ନିମନ୍ତ୍ରଣ ପତ୍ର", "Dhenkanal", "dhenkanal",
                "satsang", "Official Document", "2022", "assets/images/dhenkanal-official-invitation-card-2022.jpg",
                "Official printed invitation card for the historic Dhenkanal District Sankirtan Mahasamabesa at Old Zilla Parishad Hall, with Collector Saroj Kumar Sethi, IAS as Chief Guest.",
                "Old Zilla Parishad Hall, Dhenkanal",
                Arrays.asList("Dhenkanal", "Invitation Card", "Collectorate", "Zilla Parishad", "Official")),
            new ActivityPhoto("photo-dhenkanal-2", "ଉପଜିଲ୍ଲାପାଳ ଓ ଏସ.ଡି.ଏମ.ଙ୍କ ଶୋଭାଯାତ୍ରା ପ୍ରଶାସନିକ ଅନୁମୋଦନ ଆଦେଶ", "Dhenkanal", "dhenkanal",
                "satsang", "Official Document", "2022", "assets/images/dhenkanal-sdm-procession-govt-order-2022.jpg",
                "Administrative order from Office of Sub-Collector & SDM Dhenkanal authorizing District President Siddhartha Sankar Swain for Kirtan Mandali procession from Alasua Hata to Zilla Parishad Hall.",
                "Office of Sub-Collector & SDM, Dhenkanal",
                Arrays.asList("Dhenkanal", "Sub-Collector", "SDM Order", "Govt Permission", "Sankirtan Procession")),
            new ActivityPhoto("photo-dhenkanal-3", "ଜିଲ୍ଲା ଜଗନ୍ନାଥ ନାମ ସଂକୀର୍ତ୍ତନ ମହାସମାବେଶ ଓ ଶୋଭାଯାତ୍ରା", "Dhenkanal", "dhenkanal",
                "sankirtan", "Harinam Sankirtan", "2022", "assets/images/dhenkanal-district-sankirtan-mahasamabesa-press.jpg",
                "Grand Dhenkanal District Jagannath Nam Sankirtan Mahasamabesa in Old Zilla Parishad Hall with massive Harinam Shobhayatra, inaugurated by Collector Saroj Kumar Sethi, IAS.",
                "Old Zilla Parishad Hall & Main Town, Dhenkanal",
                Arrays.asList("Dhenkanal", "Mahasamabesa", "Harinam", "Shobhayatra", "Collectorate")),
            new ActivityPhoto("photo-dhenkanal-4", "ଜିଲ୍ଲାପାଳଙ୍କ ଦ୍ୱାରା ସଂକୀର୍ତ୍ତନ ମଣ୍ଡପ ଘୋଷଣା ଓ ସମ୍ବର୍ଦ୍ଧନା", "Dhenkanal", "dhenkanal",
                "satsang", "Official Meeting", "2022", "assets/images/dhenkanal-collector-kirtan-mandap-press.jpg",
                "Dhenkanal District Collector Saroj Kumar Sethi, IAS, being felicitated and announcing dedicated land and kirtan mandap for 20,000+ village kirtaniyas.",
                "Zilla Parishad Conference Hall, Dhenkanal",
                Arrays.asList("Dhenkanal", "District Collector", "Saroj Kumar Sethi", "Mandap Announcement")),
            new ActivityPhoto("photo-dhenkanal-5", "ଜିଲ୍ଲା ପରିଷଦ ହଲରେ ବିଶାଳ ଭକ୍ତ ସମାବେଶ ଓ ମହିଳା ସଂକୀର୍ତ୍ତନ ଶୋଭାଯାତ୍ରା", "Dhenkanal", "dhenkanal",
                "sankirtan", "Harinam Sankirtan", "2022", "assets/images/dhenkanal-hall-congregation-women-shobhayatra.jpg",
                "Hundreds of devotees packing Zilla Parishad Hall, women kirtan mandalis marching in traditional attire, signed by District President Sidhartha Sankar Swain.",
                "Zilla Parishad Hall & Town Thoroughfares, Dhenkanal",
                Arrays.asList("Dhenkanal", "Hall Congregation", "Women Sankirtan", "Shobhayatra")),
            new ActivityPhoto("photo-dhenkanal-6", "ଜିଲ୍ଲା ସଭାପତି ଶ୍ରୀ ସିଦ୍ଧାର୍ଥ ଶଙ୍କର ସ୍ୱାଇଁଙ୍କ ଅଭିଭାଷଣ ଓ ମଞ୍ଚ କାର୍ଯ୍ୟକ୍ରମ", "Dhenkanal", "dhenkanal",
                "satsang", "Official Meeting", "2022", "assets/images/dhenkanal-presidential-address-dais-proceedings.jpg",
                "District President Sri Sidhartha Sankar Swain addressing from podium, sacred Jagannath prayer rituals, and dais proceedings.",
                "Zilla Parishad Auditorium, Dhenkanal",
                Arrays.asList("Dhenkanal", "Sidhartha Sankar Swain", "Presidential Address", "Dais")),
            new ActivityPhoto("photo-dhenkanal-7", "ସାଂସଦ ମହେଶ ସାହୁଙ୍କ ଉପସ୍ଥିତିରେ ପରିଷଦର କାର୍ଯ୍ୟକାରୀ ବୈଠକ", "Dhenkanal", "dhenkanal",
                "satsang", "Official Meeting", "2024", "assets/images/dhenkanal-mp-mahesh-sahoo-executive-meeting.jpg",
                "Dhenkanal MP Shri Mahesh Sahoo addressing executive council meeting alongside District President Sidhartha Sankar Swain on Jagannath culture preservation.",
                "Dhenkanal Town Hall / Executive Office",
                Arrays.asList("Dhenkanal", "MP Mahesh Sahoo", "Executive Meeting", "Jagannath Culture")),
            new ActivityPhoto("photo-dhenkanal-8", "ଦଧିବାମନ ମନ୍ଦିରରେ ପରିଷଦ ପ୍ରସ୍ତୁତି ସମାବେଶ", "Dhenkanal", "dhenkanal",
                "satsang", "Official Meeting", "2024", "assets/images/dhenkanal-dadhi-vaman-temple-preparatory-meet.jpg",
                "Working committee preparatory meeting at sacred Sri Sri Dadhi Vaman Temple, Rathgada, chaired by District President Sidhartha Sankar Swain.",
                "Sri Sri Dadhi Vaman Temple, Rathgada, Dhenkanal",
                Arrays.asList("Dhenkanal", "Dadhi Vaman Temple", "Rathgada", "Preparatory Meeting")),

            // 6. Sambalpur (Real Ground Photo & Folk Activities)
            new ActivityPhoto("photo-sambalpur-1", "ଜିଲ୍ଲାପାଳ ଶ୍ରୀ ସିଦ୍ଧେଶ୍ୱର ବଳିରାମ ବୋନ୍ଦାର, IASଙ୍କ ସହ ଆଲୋଚନା ଓ ସମ୍ବର୍ଦ୍ଧନା", "Sambalpur", "sambalpur",
                "satsang", "Official Meeting", "2024", "assets/images/sambalpur-collector-meeting.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain and women seva mandali members in traditional Sambalpuri sarees presenting sacred uttariya and floral bouquet to District Collector & Magistrate Shri Siddheshwar Baliram Bondar, IAS.",
                "District Collectorate Office, Sambalpur",
                Arrays.asList("Sambalpur", "District Collector", "Siddheshwar Baliram Bondar", "Official Meeting", "Women Seva")),
            new ActivityPhoto("photo-sambalpur-2", "Maa Samaleswari Mahotsav Kirtan", "Sambalpur", "sambalpur",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/sambalpur-kirtan-samavesh.svg",
                "Western Odisha grand kirtan congregation where village mandalis unite with mridanga beats.",
                "Maa Samaleswari Temple Grounds, Sambalpur",
                Arrays.asList("Sambalpur", "Samaleswari", "Western Odisha")),
            new ActivityPhoto("photo-sambalpur-3", "Folk Mridanga (Khol) Training Camp", "Sambalpur", "sambalpur",
                "lok-kala", "Lok Kala & Music", "2024", "assets/images/sambalpur-mridanga-seva.svg",
                "Free residential workshop training village youth in the rhythmic arts of authentic Odissi Khol.",
                "Burla & Hirakud Cultural Centre, Sambalpur",
                Arrays.asList("Sambalpur", "Mridanga", "Lok Kala")),
            new ActivityPhoto("photo-sambalpur-4", "ଜିଲ୍ଲାପାଳ ଶ୍ରୀ ସିଦ୍ଧେଶ୍ୱର ବଳିରାମ ବୋନ୍ଦାର, IASଙ୍କୁ ପୁଷ୍ପଗୁଚ୍ଛ ସମ୍ବର୍ଦ୍ଧନା", "Sambalpur", "sambalpur",
                "satsang", "Official Meeting", "2024", "assets/images/sambalpur-collector-felicitation-closeup.jpg",
                "Ceremonial close-up felicitation of Sambalpur District Collector & Magistrate Shri Siddheshwar Baliram Bondar, IAS, by State President Sri Sidhartha Sankar Swain and women kirtan seva mandali.",
                "District Collectorate Office, Sambalpur",
                Arrays.asList("Sambalpur", "District Collector", "Siddheshwar Baliram Bondar", "Felicitation", "Women Seva")),

            // 7. Khordha
            new ActivityPhoto("photo-khordha-3", "୮ମ ରାଜ୍ୟସ୍ତରୀୟ ପୁସ୍ତକ ମହୋତ୍ସବ ଉଦଘାଟନ — ପାରମ୍ପରିକ ଲୋକକଳା ଦଳ", "Khordha", "khordha",
                "lok-kala", "Lok Kala & Cultural Teams", "2026", "assets/images/khordha-book-fair-inauguration-folk-troupe.jpg",
                "Performing at the Inauguration of 8th State level Book Fair at exhibition ground with various cultural Teams on 4/12/2026.",
                "Exhibition Ground, Bhubaneswar (Khordha)",
                Arrays.asList("Khordha", "Bhubaneswar", "Book Fair", "Exhibition Ground", "Lok Kala", "Inauguration", "2026")),
            new ActivityPhoto("photo-khordha-4", "୮ମ ରାଜ୍ୟସ୍ତରୀୟ ପୁସ୍ତକ ମହୋତ୍ସବ — ସାଂସ୍କୃତିକ ଦଳ ସହ ପରିବେଷଣ", "Khordha", "khordha",
                "lok-kala", "Lok Kala & Cultural Teams", "2026", "assets/images/khordha-book-fair-cultural-team-evening.jpg",
                "Performing at the Inauguration of 8th State level Book Fair at exhibition ground with various cultural Teams on 4/12/2026.",
                "Exhibition Ground, Bhubaneswar (Khordha)",
                Arrays.asList("Khordha", "Bhubaneswar", "Book Fair", "Exhibition Ground", "Cultural Teams", "Lok Kala", "2026")),
            new ActivityPhoto("photo-khordha-1", "Barunei Peetha Prabhat Pheri", "Khordha", "khordha",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/khordha-barunei-sankirtan.svg",
                "Early morning Harinam procession along the historic Barunei hills with hundreds of devotees.",
                "Maa Barunei Peetha, Khordha",
                Arrays.asList("Khordha", "Barunei", "Prabhat Pheri")),
            new ActivityPhoto("photo-khordha-2", "Youth Sanskar & Bhagavata Discourses", "Khordha", "khordha",
                "satsang", "Satsang & Youth", "2025", "assets/images/khordha-gita-satsang.svg",
                "Spiritual youth gathering exploring the teachings of Srimad Bhagavata and Sanatana values.",
                "Jatni & Khordha Town Satsang Bhavan",
                Arrays.asList("Khordha", "Bhagavata", "Youth")),

            // 8. Balasore (Real Ground Photos & Coastal Activities)
            new ActivityPhoto("photo-balasore-1", "ବାଲେଶ୍ୱର ଜିଲ୍ଲାପାଳଙ୍କୁ ସ୍ମାରକପତ୍ର ପ୍ରଦାନ", "Balasore", "balasore",
                "satsang", "Official Meeting", "2024", "assets/images/balasore-collector-memorandum.jpg",
                "Official representation and memorandum submission to District Collector & Magistrate Balasore at Collectorate office.",
                "District Collectorate Office, Balasore",
                Arrays.asList("Balasore", "District Collector", "Official Meeting", "Memorandum")),
            new ActivityPhoto("photo-balasore-2", "ଜିଲ୍ଲାପାଳଙ୍କୁ ସମ୍ବର୍ଦ୍ଧନା ଓ ଅଭିନନ୍ଦନ ପତ୍ର ପ୍ରଦାନ", "Balasore", "balasore",
                "satsang", "Official Felicitation", "2024", "assets/images/balasore-collector-felicitation-citation.jpg",
                "Presenting framed honorary Felicitation Citation (ଅଭିନନ୍ଦନ ପତ୍ର) to Balasore District Magistrate & Collector.",
                "District Collectorate Office, Balasore",
                Arrays.asList("Balasore", "Felicitation", "Citation", "Official Meeting")),
            new ActivityPhoto("photo-balasore-3", "Khirachora Gopinath Nagar Kirtan", "Balasore", "balasore",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/balasore-kirtan-samaroh.svg",
                "Grand congregational Harinam procession around the historic Remuna & Balasore heritage peethas.",
                "Remuna Khirachora Gopinath Temple, Balasore",
                Arrays.asList("Balasore", "Remuna", "Gopinath", "Nagar Kirtan")),
            new ActivityPhoto("photo-balasore-4", "Coastal Pilgrim & Sadhu Annadan", "Balasore", "balasore",
                "annadan", "Annadan Seva", "2024", "assets/images/balasore-annadan-seva.svg",
                "Free nutritious Mahaprasad distribution to coastal fishermen communities and visiting pilgrims.",
                "Chandipur & Baleswar Town, Balasore",
                Arrays.asList("Balasore", "Annadan", "Coastal Seva")),

            // 9. Mayurbhanj
            new ActivityPhoto("photo-mayurbhanj-1", "Dwitiya Srikhetra Baripada Rath Sankirtan", "Mayurbhanj", "mayurbhanj",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/mayurbhanj-dwitiya-srikhetra.svg",
                "Devotees celebrating traditional Haribaldev Jew Ratha Yatra with sacred kirtan along the grand avenue.",
                "Grand Road, Baripada, Mayurbhanj",
                Arrays.asList("Mayurbhanj", "Baripada", "Dwitiya Srikhetra", "Rath Yatra")),
            new ActivityPhoto("photo-mayurbhanj-2", "Tribal Devotional Folk Arts & Sangeet", "Mayurbhanj", "mayurbhanj",
                "lok-kala", "Lok Kala & Music", "2024", "assets/images/mayurbhanj-tribal-lok-kala.svg",
                "Reviving ancestral tribal rhythm traditions and Jagannath bhajan renditions across Mayurbhanj.",
                "Similipal Peripheral Cultural Bhavan, Mayurbhanj",
                Arrays.asList("Mayurbhanj", "Tribal Bhajan", "Lok Kala")),

            // 10. Jagatsinghpur
            new ActivityPhoto("photo-jagatsinghpur-1", "Maa Sarala Peetha Morning Prabhat Pheri", "Jagatsinghpur", "jagatsinghpur",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/jagatsinghpur-sarala-sankirtan.svg",
                "Early dawn Harinam yatras connecting Sarala Kshetra and coastal village mandalis.",
                "Maa Sarala Peetha, Jhankada, Jagatsinghpur",
                Arrays.asList("Jagatsinghpur", "Sarala Peetha", "Prabhat Pheri")),
            new ActivityPhoto("photo-jagatsinghpur-2", "Mahanadi Coastal Delta Community Seva", "Jagatsinghpur", "jagatsinghpur",
                "annadan", "Annadan Seva", "2024", "assets/images/jagatsinghpur-annadan-seva.svg",
                "Providing emergency food aid and community feast to flood-affected coastal hamlets.",
                "Kujang & Paradip coastal belt, Jagatsinghpur",
                Arrays.asList("Jagatsinghpur", "Annadan", "Relief Seva")),

            // 11. Cuttack
            new ActivityPhoto("photo-cuttack-1", "Mahanadi Gadagadia Ghat Akhanda Yajna", "Cuttack", "cuttack",
                "sankirtan", "Harinam Sankirtan", "2024", "assets/images/cuttack-mahanadi-yajna.svg",
                "24-hour non-stop Akhanda Harinam Mahayajna on the banks of sacred river Mahanadi.",
                "Gadagadia Ghat, Mahanadi, Cuttack",
                Arrays.asList("Cuttack", "Mahanadi", "Akhanda Yajna")),
            new ActivityPhoto("photo-cuttack-2", "Millennium City Pala & Daskathia Utsav", "Cuttack", "cuttack",
                "lok-kala", "Lok Kala & Music", "2025", "assets/images/cuttack-pala-sangeet.svg",
                "State confluence of master Pala performers and traditional Odissi devotional singers.",
                "Kala Vikash Kendra, Cuttack",
                Arrays.asList("Cuttack", "Pala", "Daskathia", "Lok Kala")),

            // 12. Sundargarh
            new ActivityPhoto("photo-sundargarh-1", "Vedavyas & Forest Belt Sankirtan Yatra", "Sundargarh", "sundargarh",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/sundargarh-gramin-kirtan.svg",
                "Spiritual outreach and Harinam yatras uniting rural mining and tribal communities.",
                "Vedavyas Temple Sangam, Rourkela, Sundargarh",
                Arrays.asList("Sundargarh", "Vedavyas", "Rourkela", "Sankirtan")),
            new ActivityPhoto("photo-sundargarh-2", "Gita Jayanti & Youth Character Camp", "Sundargarh", "sundargarh",
                "satsang", "Satsang & Youth", "2025", "assets/images/sundargarh-youth-sanskar.svg",
                "Empowering young college and school students with timeless ethical and spiritual values.",
                "Bonaigarh & Sundargarh Town, Sundargarh",
                Arrays.asList("Sundargarh", "Gita Jayanti", "Youth Sanskar")),

            // 13. Nuapada
            new ActivityPhoto("photo-nuapada-1", "Yogeswar Peetha Harinam Samavesh", "Nuapada", "nuapada",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/nuapada-yogeswar-sankirtan.svg",
                "Mass gathering of border village bhajan mandalis chanting the holy names in unison.",
                "Yogeswar Temple, Khariar, Nuapada",
                Arrays.asList("Nuapada", "Yogeswar", "Khariar", "Sankirtan")),
            new ActivityPhoto("photo-nuapada-2", "Drought Relief & Rural Annadan Seva", "Nuapada", "nuapada",
                "annadan", "Annadan Seva", "2024", "assets/images/nuapada-gramin-seva.svg",
                "Serving food grains, drinking water, and winter aid to remote tribal settlements.",
                "Sinapali & Boden rural blocks, Nuapada",
                Arrays.asList("Nuapada", "Annadan", "Drought Relief")),

            // 14. Balangir
            new ActivityPhoto("photo-balangir-1", "Harishankar Kshetra Gandhamardan Yajna", "Balangir", "balangir",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/balangir-harishankar-kirtan.svg",
                "Sacred Akhanda Nam yajna held in the foothills of medicinal Gandhamardan mountain.",
                "Harishankar Temple Grounds, Balangir",
                Arrays.asList("Balangir", "Harishankar", "Gandhamardan", "Akhanda Yajna")),
            new ActivityPhoto("photo-balangir-2", "Sambalpuri Devotional Folk Sammelan", "Balangir", "balangir",
                "lok-kala", "Lok Kala & Music", "2024", "assets/images/balangir-sambalpuri-bhajan.svg",
                "Preserving traditional Western Odisha devotional folk ragas and rhythmic instruments.",
                "Koshal Kalamandal, Balangir Town",
                Arrays.asList("Balangir", "Sambalpuri Folk", "Lok Kala")),

            // 15. Boudh
            new ActivityPhoto("photo-boudh-1", "Mahanadi Valley Rameswar Kirtan Yatra", "Boudh", "boudh",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/boudh-rameswar-kirtan.svg",
                "Congregational chanting along ancient temple ghats in central Odisha Mahanadi valley.",
                "Rameswar Temple Ghat, Boudh",
                Arrays.asList("Boudh", "Mahanadi", "Rameswar", "Sankirtan")),
            new ActivityPhoto("photo-boudh-2", "Sadhu & Pilgrim Seva Shivir", "Boudh", "boudh",
                "annadan", "Annadan Seva", "2024", "assets/images/boudh-sadhu-seva.svg",
                "Serving passing pilgrims, ascetics, and organizing community satsang feasts.",
                "Harbhanga & Boudh Town, Boudh",
                Arrays.asList("Boudh", "Sadhu Seva", "Annadan")),

            // 16. Bargarh
            new ActivityPhoto("photo-bargarh-1", "Dhanu Yatra Mahotsav Sankirtan", "Bargarh", "bargarh",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/bargarh-dhanuyatra-kirtan.svg",
                "Mass kirtan procession accompanying Lord Krishna during the world's largest open-air theatre.",
                "Dhanu Yatra Grounds, Bargarh Town",
                Arrays.asList("Bargarh", "Dhanu Yatra", "Sankirtan")),
            new ActivityPhoto("photo-bargarh-2", "Nrusinghanath Peetha Gramin Seva", "Bargarh", "bargarh",
                "satsang", "Satsang & Youth", "2025", "assets/images/bargarh-nrusinghanath-seva.svg",
                "Empowering village kirtaniyas with mridanga instruments and organising spiritual discourses.",
                "Nrusinghanath Temple Peetha, Bargarh",
                Arrays.asList("Bargarh", "Nrusinghanath", "Gramin Seva")),

            // 17. Jharsuguda
            new ActivityPhoto("photo-jharsuguda-1", "ଝାରସୁଗୁଡ଼ା ମହିଳା ସଂକୀର୍ତ୍ତନ ସେବା ମଣ୍ଡଳୀର ମହାସମାବେଶ", "Jharsuguda", "jharsuguda",
                "sankirtan", "Women Sankirtan Mandali", "2024", "assets/images/jharsuguda-women-sankirtan-samavesh.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain with the vibrant Jharsuguda women sankirtan seva mandali in traditional Sambalpuri handloom sarees, dedicated to preserving Western Odisha Harinam folk traditions.",
                "Jharsuguda District Headquarters, Jharsuguda",
                Arrays.asList("Jharsuguda", "Women Mandali", "Sambalpuri Handloom", "Sankirtan Seva")),
            new ActivityPhoto("photo-jharsuguda-2", "ଝାରସୁଗୁଡ଼ା ମହିଳା ମଣ୍ଡଳୀ ଆଲୋଚନା ଓ ବେତ ଫୁଲତୋଡ଼ା ସମ୍ବର୍ଦ୍ଧନା", "Jharsuguda", "jharsuguda",
                "satsang", "Meeting & Felicitation", "2024", "assets/images/jharsuguda-women-mandali-felicitation.jpg",
                "Parishad State President Sri Sidhartha Sankar Swain being welcomed and felicitated with handcrafted traditional cane bouquets by Jharsuguda women sankirtan seva mandali members and cultural organizers.",
                "Jharsuguda Seva Bhavan, Jharsuguda",
                Arrays.asList("Jharsuguda", "Felicitation", "Women Mandali", "Traditional Cane Bouquet")),
            new ActivityPhoto("photo-jharsuguda-3", "Jharsuguda & Brajrajnagar Nagar Sankirtan", "Jharsuguda", "jharsuguda",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/jharsuguda-kirtan-mandali.svg",
                "Harinam Sankirtan procession through Jharsuguda and Brajrajnagar town peethas with dhol and mridanga.",
                "Jharsuguda & Brajrajnagar Towns, Jharsuguda",
                Arrays.asList("Jharsuguda", "Brajrajnagar", "Nagar Sankirtan")),
            new ActivityPhoto("photo-jharsuguda-4", "Paschima Odisha Tribal & Gramin Seva", "Jharsuguda", "jharsuguda",
                "annadan", "Annadan Seva", "2025", "assets/images/jharsuguda-gramin-seva.svg",
                "Community Annadan and warm clothes distribution for industrial and rural laborers in Kolabira and Laikera.",
                "Kolabira & Laikera Blocks, Jharsuguda",
                Arrays.asList("Jharsuguda", "Gramin Seva", "Annadan")),

            // 18. Kalahandi
            new ActivityPhoto("photo-kalahandi-1", "Maa Manikeswari Chhatar Yatra Sankirtan", "Kalahandi", "kalahandi",
                "sankirtan", "Harinam Sankirtan", "2025", "assets/images/kalahandi-chhatar-yatra.svg",
                "Ecstatic Harinam Sankirtan procession accompanying Maa Manikeswari during the historic Bhawanipatna Chhatar Yatra.",
                "Bhawanipatna & Manikeswari Temple, Kalahandi",
                Arrays.asList("Kalahandi", "Chhatar Yatra", "Manikeswari", "Sankirtan")),
            new ActivityPhoto("photo-kalahandi-2", "Thuamul Rampur Tribal & Gramin Seva", "Kalahandi", "kalahandi",
                "annadan", "Annadan Seva", "2025", "assets/images/kalahandi-gramin-seva.svg",
                "Community Annadan, dry rations and winter blanket distribution for indigenous families across Thuamul Rampur.",
                "Thuamul Rampur & Lanjigarh, Kalahandi",
                Arrays.asList("Kalahandi", "Thuamul Rampur", "Gramin Seva", "Annadan"))
        );

        photoRepository.saveAll(photos);
    }

    private void seedDocuments() {
        List<AuthDocument> docs = Arrays.asList(
            new AuthDocument(
                "Certificate of Registration of Societies (Act XXI of 1860)",
                "registration",
                "87/ 18201800077 of 2018-2019",
                "Office of the Registrar of Societies, Odisha (Cuttack)",
                "2019",
                "Official legal registration certificate under Societies Registration Act (No. XXI of 1860) granted to Sri Sri Jagannath Nam Sankirtan Parisad at Baramunda, Bhubaneswar, Khurdha, Odisha.",
                "society-registration-certificate.jpg",
                "assets/docs/society-registration-certificate.jpg",
                "IMAGE",
                "145 KB"
            ),
            new AuthDocument(
                "Ministry of Social Justice & Empowerment - Certificate of Enrollment",
                "government",
                "OR/00055330",
                "Ministry of Social Justice & Empowerment (MoSJ&E), Govt. of India",
                "2020",
                "Official Certificate of Enrollment granted to Sri Sri Jagannath Nama Sankirtan Lok Kala Parisad Odisha under e-Anudaan (eMSJE Portal) in association with National Informatics Centre (NIC).",
                "mosje-certificate-of-enrollment.jpg",
                "assets/docs/mosje-certificate-of-enrollment.jpg",
                "IMAGE",
                "132 KB"
            ),
            new AuthDocument(
                "Police Commissionerate Statutory Permission Licence (Page 1)",
                "government",
                "Licence No. 815 / L.Cell (Memo 4411)",
                "Dy. Commissioner of Police, Bhubaneswar-Cuttack",
                "2023",
                "Statutory Permission Licence granted under Section-29 and Section 8(2) of Orissa Urban Police Act, 2003 for 2000-person Spiritual Meeting & Sankirtan Assembly at Near Xavier Square, Loyola School Field, Maitri Vihar, Bhubaneswar.",
                "police-commissionerate-license-p1.jpg",
                "assets/docs/police-commissionerate-license-p1.jpg",
                "IMAGE",
                "190 KB"
            ),
            new AuthDocument(
                "Police Commissionerate Permission Licence Terms & Seal (Page 2)",
                "government",
                "Memo No. 4411 / L.Cell",
                "Dy. Commissioner of Police, Bhubaneswar",
                "2023",
                "Official signed terms, conditions, sound limiter compliance (65 dB limit), and official police dispatch endorsement for the spiritual congregation.",
                "police-commissionerate-license-p2.jpg",
                "assets/docs/police-commissionerate-license-p2.jpg",
                "IMAGE",
                "182 KB"
            ),
            new AuthDocument(
                "Society Registration Money Receipt & Treasury Challan",
                "registration",
                "App No. 1820231100405",
                "Directorate of Treasuries & Inspection, Odisha",
                "2023",
                "Official government fee payment receipt (Challan Txn No. 35CF09791E, Bank Txn 0851486119136) for Shri Shri Jagannath Nam Sankirtan Lok Kala Parisad, Odisha, Bhubaneswar.",
                "society-registration-money-receipt.jpg",
                "assets/docs/society-registration-money-receipt.jpg",
                "IMAGE",
                "297 KB"
            ),
            new AuthDocument(
                "Official Bank Account & UPI Donation QR (State Bank of India)",
                "donation",
                "UPI ID: srisrijagannath@sbi",
                "State Bank of India (SBI) • SRI SRIJAGANNATH NAMA SANKIRT",
                "2026",
                "Helping hand to poor tribal artists and hari bhaktas , all donations are used in distribution of musical instruments, clothings and mahaprasad annadan, Youth seva, etc.",
                "sbi-upi-donation-qr.png",
                "assets/docs/sbi-upi-donation-qr.png",
                "IMAGE",
                "742 KB"
            ),
            new AuthDocument(
                "Income Tax Department - Permanent Account Number (PAN) Card",
                "tax",
                "PAN: ....... 4L",
                "Income Tax Department, Govt. of India (भारत सरकार)",
                "2024",
                "Official Permanent Account Number (PAN) card issued by the Income Tax Department, Government of India, to Sri Sri Jagannath Nama Sankirtan Lok Kala Parisad Odisha (Date of Incorporation/Formation: 20/04/2024). Valid statutory tax identity card for all legal and banking operations.",
                "income-tax-pan-card.jpg",
                "assets/docs/income-tax-pan-card.jpg",
                "IMAGE",
                "398 KB"
            )
        );

        documentRepository.saveAll(docs);
    }
}
