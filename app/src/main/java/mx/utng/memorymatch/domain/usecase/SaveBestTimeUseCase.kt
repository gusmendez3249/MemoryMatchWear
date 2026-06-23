package mx.utng.memorymatch.domain.usecase

import mx.utng.memorymatch.domain.repository.BestTimeRepository

class SaveBestTimeUseCase(
    private val repository: BestTimeRepository
) {
    suspend operator fun invoke(timeMillis: Long) {
        repository.saveBestTime(timeMillis)
    }
}
