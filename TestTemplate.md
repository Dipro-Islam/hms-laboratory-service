# Analyzer Attribute  Setup Api Documentation

POST/PUT\
`/test-template-setup`

request body

```
TestTemplateDto{
id	string
templateName	string
templateDescription	string
resultEntryForm	string
reportPrintFile	string
reportTitle	string
testMethod	string
interpretation	string
reportComment	string
parentId	string
testItemList	[...]
patientTestResultList	[...]
enabled	boolean
}
```

response body

```
TestTemplateDto{
id	string
templateName	string
templateDescription	string
resultEntryForm	string
reportPrintFile	string
reportTitle	string
testMethod	string
interpretation	string
reportComment	string
parentId	string
testItemList	[...]
patientTestResultList	[...]
enabled	boolean
}
```

DELETE\
`/test-template-setup`\
request param `id`

GET\
`/test-template-setup`\
request param `id`

response body

```
ApiResponseTestTemplateDto{
data	TestTemplateDto{
id	string
templateName	string
templateDescription	string
resultEntryForm	string
reportPrintFile	string
reportTitle	string
testMethod	string
interpretation	string
reportComment	string
parentId	string
testItemList	[...]
patientTestResultList	[...]
enabled	boolean
}
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

GET (ALL)\
`/test-template-setup/all`

response body

```
ApiResponseListTestTemplateDto{
data	[TestTemplateDto{
id	string
templateName	string
templateDescription	string
resultEntryForm	string
reportPrintFile	string
reportTitle	string
testMethod	string
interpretation	string
reportComment	string
parentId	string
testItemList	[...]
patientTestResultList	[...]
enabled	boolean
}]
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

SEARCH\
method post\
`/test-template-setup/search`

Request Body

```
TestTemplateSearchDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
templateName	string
reportTitle	string
reportPrintFile	string
resultEntryForm	string
globalSearchText	string
}
```
