package service;

import dto.MatchListDto;
import dto.PageDto;
import entities.MatchEntity;
import mapper.MatchMapper;
import repository.MatchRepository;

import java.util.List;


public class MatchesHistoryService {
    private static final int PAGE_SIZE = 5;
    private static final int DEFAULT_PAGE = 1;
    private static final MatchesHistoryService INSTANCE = new MatchesHistoryService();

    private MatchesHistoryService() {

    }


    public PageDto getMatches(Integer page, String nameFilter) {
        long totalCount;
        boolean hasNext;
        boolean hasPrevious;
        List<MatchEntity> matchEntities;
        if (page == null || page < 1) {
            page = DEFAULT_PAGE;
        }
        if (nameFilter == null || nameFilter.isBlank()) {
            totalCount = MatchRepository.getInstance().countAll();
        } else {
            totalCount = MatchRepository.getInstance().countByPlayerName(nameFilter);
        }

        int totalPages = (int) ((totalCount + PAGE_SIZE - 1) / PAGE_SIZE);

        if (totalPages == 0) {
            totalPages = DEFAULT_PAGE;
        }

        if (totalPages > 0 && page > totalPages) {
            page = totalPages;
        }

        int offset = (page - 1) * PAGE_SIZE;

        if (nameFilter == null || nameFilter.isBlank()) {
            matchEntities = MatchRepository.getInstance().findAll(PAGE_SIZE, offset);
        } else {
            matchEntities = MatchRepository.getInstance().findByPlayerName(PAGE_SIZE, offset, nameFilter);
        }

        List<MatchListDto> matchDtoList = matchEntities.stream().map(MatchMapper::toMatchListDto).toList();

        hasPrevious = page > 1;
        hasNext = page < totalPages;

        return PageDto.builder().matches(matchDtoList).currentPage(page)
                .totalPages(totalPages).hasNext(hasNext).hasPrevious(hasPrevious)
                .filter(nameFilter).build();
    }

    public static MatchesHistoryService getInstance() {
        return INSTANCE;
    }
}
