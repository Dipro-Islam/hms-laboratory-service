package co.egen.somch.lis.service.testItemAttribute;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.TestItemAttributeDto;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestItemAttribute;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestItemAttribute;
import co.egen.somch.lis.projection.QTestItemAttributeProjection;
import co.egen.somch.lis.projection.TestItemAttributeProjection;
import co.egen.somch.lis.repository.TestItemAttributeRepository;
import co.egen.somch.lis.service.predicate.TestItemAttributePredicate;
import co.egen.somch.lis.service.transform.TestItemAttributeSetupTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.IterableUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

import static co.egen.somch.lis.service.transform.TestItemAttributeSetupTransformService.toTestAttributeDtoList;
import static co.egen.somch.lis.service.transform.TestItemAttributeSetupTransformService.toTestItemAttribute;
import static co.egen.somch.lis.service.transform.TestItemAttributeSetupTransformService.toTestItemDtoList;

@Slf4j
@Service
@AllArgsConstructor
public class TestItemAttributeServiceImpl implements TestItemAttributeService {

  private final TestItemAttributeRepository testItemAttributeRepository;
  private final EntityManager entityManager;

  @Override
  public TestItemAttributeDto saveTestTestItemAttribute(TestItemAttributeDto testItemAttributeDto) {
    return TestItemAttributeSetupTransformService
      .toTestItemAttributeDto(testItemAttributeRepository.save(toTestItemAttribute(new TestItemAttribute(), testItemAttributeDto)), new TestItemAttributeDto());
  }

  @Override
  public TestItemAttributeDto updateTestTestItemAttribute(TestItemAttributeDto testItemAttributeDto) {
    TestItemAttribute testItemAttribute = toTestItemAttribute(new TestItemAttribute(), testItemAttributeDto);
    testItemAttribute.setEnabled(testItemAttributeDto.getEnabled());
    TestItemAttribute testItemAttributeFromDb = testItemAttributeRepository.save(testItemAttribute);
    return TestItemAttributeSetupTransformService.toTestItemAttributeDto(testItemAttributeFromDb, new TestItemAttributeDto());
  }

  @Override
  public void deleteTestTestItemAttribute(String id) {
    testItemAttributeRepository.deleteById(id);
  }

  @Override
  public Page<TestItemAttributeProjection> getAllTestTestItemAttribute(GlobalTextSearchDto globalTextSearchDto, Pageable pageable) {
    Predicate predicate = TestItemAttributePredicate.searchItemAttribute(globalTextSearchDto);
    Pageable pageable1 = PageRequest.of(globalTextSearchDto.getPage(), globalTextSearchDto.getSize(), Sort.by("createdDate").descending());
    final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    final QTestItem qTestItem = QTestItem.testItem;
    final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    final JPAQuery<TestItemAttribute> testItemAttributeJPAQuery = new JPAQuery<>(entityManager);
    testItemAttributeJPAQuery
      .from(qTestItemAttribute)
      .leftJoin(qTestItem).on(qTestItemAttribute.testItem.id.eq(qTestItem.id))
      .leftJoin(qTestItemAttributeGroup).on(qTestItemAttribute.testItemAttributeGroup.id.eq(qTestItemAttributeGroup.id))
      .where(predicate).orderBy(qTestItemAttribute.createdDate.desc())
      .limit(pageable1.getPageSize())
      .offset(pageable1.getOffset());

    List<TestItemAttributeProjection> testItemAttributeProjectionList = testItemAttributeJPAQuery.select(new QTestItemAttributeProjection(
      qTestItemAttribute.id,
      qTestItem.id,
      qTestItemAttribute.attributeSerialNo,
      qTestItemAttribute.attributeName,
      qTestItemAttribute.attributeGroupSerialNo,
      qTestItemAttributeGroup.id,
      qTestItemAttribute.defaultValue,
      qTestItemAttribute.resultUnit,
      qTestItemAttribute.normalRange,
      qTestItemAttribute.showInd,
      qTestItemAttribute.enabled,
      qTestItemAttribute.measurementUnit
    )).fetch();
    return new PageImpl<>(testItemAttributeProjectionList, pageable, IterableUtils.size(testItemAttributeRepository.findAll(predicate)));
  }

  @Override
  public List<TestItemAttributeProjection> getAllTestTestItemAttribute() {
    final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    final QTestItem qTestItem = QTestItem.testItem;
    final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    final JPAQuery<TestItem> testItemAttributeJPAQuery = new JPAQuery<>(entityManager);
    testItemAttributeJPAQuery.from(qTestItemAttribute)
      .leftJoin(qTestItem).on(qTestItemAttribute.testItem.id.eq(qTestItem.id))
      .leftJoin(qTestItemAttributeGroup).on(qTestItemAttribute.testItemAttributeGroup.id.eq(qTestItemAttributeGroup.id));
    List<TestItemAttributeProjection> testItemAttributeProjectionList = testItemAttributeJPAQuery.select(new QTestItemAttributeProjection(
      qTestItemAttribute.id,
      qTestItem.id,
      qTestItemAttribute.attributeSerialNo,
      qTestItemAttribute.attributeName,
      qTestItemAttribute.attributeGroupSerialNo,
      qTestItemAttributeGroup.id,
      qTestItemAttribute.defaultValue,
      qTestItemAttribute.resultUnit,
      qTestItemAttribute.normalRange,
      qTestItemAttribute.showInd,
      qTestItemAttribute.enabled,
      qTestItemAttribute.measurementUnit
    )).fetch();

    return testItemAttributeProjectionList;
  }

  @Override
  public TestItemAttributeProjection getTestItemAttribute(String id) {
    final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    final QTestItem qTestItem = QTestItem.testItem;
    final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    final JPAQuery<TestItem> qTestItemJPAQuery = new JPAQuery<>(entityManager);
    return qTestItemJPAQuery.from(qTestItemAttribute)
      .leftJoin(qTestItem).on(qTestItemAttribute.testItem.id.eq(qTestItem.id))
      .leftJoin(qTestItemAttributeGroup).on(qTestItemAttribute.testItemAttributeGroup.id.eq(qTestItemAttributeGroup.id))
      .where(qTestItemAttribute.id.eq(id)).select(new QTestItemAttributeProjection(
        qTestItemAttribute.id,
        qTestItem.id,
        qTestItemAttribute.attributeSerialNo,
        qTestItemAttribute.attributeName,
        qTestItemAttribute.attributeGroupSerialNo,
        qTestItemAttributeGroup.id,
        qTestItemAttribute.defaultValue,
        qTestItemAttribute.resultUnit,
        qTestItemAttribute.normalRange,
        qTestItemAttribute.showInd,
        qTestItemAttribute.enabled,
        qTestItemAttribute.measurementUnit
      )).fetchFirst();

  }

  @Override
  public List<TestItemAttributeProjection> getItemAttributeListByTestItemId(String id) {
    final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    final QTestItem qTestItem = QTestItem.testItem;
    final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    final JPAQuery<TestItem> qTestItemJPAQuery = new JPAQuery<>(entityManager);
    return qTestItemJPAQuery.from(qTestItemAttribute)
      .leftJoin(qTestItem).on(qTestItemAttribute.testItem.id.eq(qTestItem.id))
      .leftJoin(qTestItemAttributeGroup).on(qTestItemAttribute.testItemAttributeGroup.id.eq(qTestItemAttributeGroup.id))
      .where(qTestItemAttribute.testItemId.eq(id))
      .orderBy(qTestItemAttribute.attributeName.asc())
      .select(new QTestItemAttributeProjection(
        qTestItemAttribute.id,
        qTestItem.id,
        qTestItemAttribute.attributeSerialNo,
        qTestItemAttribute.attributeName,
        qTestItemAttribute.attributeGroupSerialNo,
        qTestItemAttributeGroup.id,
        qTestItemAttribute.defaultValue,
        qTestItemAttribute.resultUnit,
        qTestItemAttribute.normalRange,
        qTestItemAttribute.showInd,
        qTestItemAttribute.enabled,
        qTestItemAttributeGroup.attributeGroupName,
        qTestItemAttribute.groupSequence,
        qTestItemAttribute.groupInd,
        qTestItemAttribute.measurementUnit
      )).fetch();


  }

  @Override
  public List<TestItemAttributeDto> getTestItemAttributeByTestItemId(String id) {

    final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    final QTestItem qTestItem = QTestItem.testItem;
    final JPAQuery<TestItemAttribute> qTestItemJPAQuery = new JPAQuery<>(entityManager);

    List<TestItemAttribute> testItemAttributeList = qTestItemJPAQuery.from(qTestItemAttribute)
            .leftJoin(qTestItemAttribute.testItem, qTestItem).fetchJoin()
            .where(qTestItemAttribute.testItem.id.eq(id).and(qTestItemAttribute.enabled.eq(true)))
            .fetch();
    return toTestAttributeDtoList(testItemAttributeList);
  }

  @Override
  public boolean isAlreadyTestItemAttributeExistByTestItemAttributeName(String name) {
    if (testItemAttributeRepository.findByAttributeName(name).isPresent()) {
      return true;
    }
    return false;
  }

}
